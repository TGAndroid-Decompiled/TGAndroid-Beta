package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class ko1 implements zr8, um3 {
    public final boolean a;
    public final int b;
    public final Object c;
    public final Object d;

    public ko1(yv1 yv1Var, boolean z, dc7 dc7Var, int i) {
        this.c = yv1Var;
        this.a = z;
        this.d = dc7Var;
        this.b = i;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        int i;
        yv1 yv1Var = (yv1) this.c;
        dc7 dc7Var = (dc7) this.d;
        if (this.a) {
            ?? tLMethod = new TLMethod();
            tLMethod.list = new ArrayList<>();
            tLMethod.peer = yv1Var.getMessagesController().n1(dc7.E0(dc7Var.k));
            tLMethod.msg_id = dc7Var.j1();
            if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    i = this.b;
                    if (i2 >= i) {
                        break;
                    }
                    i3 = Math.max(i3, tL_messageMediaToDo.todo.list.get(i2).id);
                    i2++;
                }
                while (i < tL_messageMediaToDo.todo.list.size()) {
                    gvc gvcVar = tL_messageMediaToDo.todo.list.get(i);
                    if (gvcVar.id <= i3) {
                        gvcVar.id = i3 + 1;
                    }
                    tLMethod.list.add(gvcVar);
                    i3 = Math.max(i3, gvcVar.id);
                    i++;
                }
                TLRPC.MessageMedia messageMedia2 = dc7Var.k.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                    tL_messageMediaToDo.completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
                }
            }
            dc7Var.k.media = messageMedia;
            yv1Var.getConnectionsManager().sendRequest(tLMethod, null);
            return;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia3 = dc7Var.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia3).completions;
            }
        }
        dc7Var.k.media = messageMedia;
        yv1Var.getSendMessagesHelper().s(dc7Var, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.I1;
        long j = ((bn7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (gj3.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (gj3.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!mk7.w1(i3).C(bundle, an3Var, null, null)) {
            return true;
        }
        ex7.f(i3).k(ex7.s, new Object[0]);
        zz6.e0(i3).W1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        lr5 O = launchActivity.O();
        ((ActionBarLayout) O).U(new yv1(bundle), true, false);
        return true;
    }

    @Override
    public final boolean w(an3 an3Var) {
        return false;
    }

    public ko1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}
