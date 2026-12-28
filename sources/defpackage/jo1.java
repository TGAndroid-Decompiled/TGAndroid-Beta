package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class jo1 implements hq8, tm3 {
    public final boolean a;
    public final int b;
    public final Object c;
    public final Object d;

    public jo1(yv1 yv1Var, boolean z, xa7 xa7Var, int i) {
        this.c = yv1Var;
        this.a = z;
        this.d = xa7Var;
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
        xa7 xa7Var = (xa7) this.d;
        if (this.a) {
            ?? tLMethod = new TLMethod();
            tLMethod.list = new ArrayList<>();
            tLMethod.peer = yv1Var.getMessagesController().n1(xa7.E0(xa7Var.k));
            tLMethod.msg_id = xa7Var.j1();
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
                    nsc nscVar = tL_messageMediaToDo.todo.list.get(i);
                    if (nscVar.id <= i3) {
                        nscVar.id = i3 + 1;
                    }
                    tLMethod.list.add(nscVar);
                    i3 = Math.max(i3, nscVar.id);
                    i++;
                }
                TLRPC.MessageMedia messageMedia2 = xa7Var.k.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                    tL_messageMediaToDo.completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
                }
            }
            xa7Var.k.media = messageMedia;
            yv1Var.getConnectionsManager().sendRequest(tLMethod, null);
            return;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia3 = xa7Var.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia3).completions;
            }
        }
        xa7Var.k.media = messageMedia;
        yv1Var.getSendMessagesHelper().s(xa7Var, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.I1;
        long j = ((wl7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (fj3.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (fj3.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!gj7.w1(i3).C(bundle, zm3Var, null, null)) {
            return true;
        }
        yv7.f(i3).k(yv7.s, new Object[0]);
        sy6.e0(i3).W1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        jr5 O = launchActivity.O();
        ((ActionBarLayout) O).U(new yv1(bundle), true, false);
        return true;
    }

    @Override
    public final boolean w(zm3 zm3Var) {
        return false;
    }

    public jo1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}
