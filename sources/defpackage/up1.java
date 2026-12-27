package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class up1 implements ry8, tp3 {
    public final boolean a;
    public final int b;
    public final Object c;
    public final Object d;

    public up1(rx1 rx1Var, boolean z, vh7 vh7Var, int i) {
        this.c = rx1Var;
        this.a = z;
        this.d = vh7Var;
        this.b = i;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        int i;
        rx1 rx1Var = (rx1) this.c;
        vh7 vh7Var = (vh7) this.d;
        if (this.a) {
            ?? tLMethod = new TLMethod();
            tLMethod.list = new ArrayList<>();
            tLMethod.peer = rx1Var.getMessagesController().n1(vh7.E0(vh7Var.k));
            tLMethod.msg_id = vh7Var.i1();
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
                    q9c q9cVar = tL_messageMediaToDo.todo.list.get(i);
                    if (q9cVar.id <= i3) {
                        q9cVar.id = i3 + 1;
                    }
                    tLMethod.list.add(q9cVar);
                    i3 = Math.max(i3, q9cVar.id);
                    i++;
                }
                TLRPC.MessageMedia messageMedia2 = vh7Var.k.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                    tL_messageMediaToDo.completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
                }
            }
            vh7Var.k.media = messageMedia;
            rx1Var.getConnectionsManager().sendRequest(tLMethod, null);
            return;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia3 = vh7Var.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia3).completions;
            }
        }
        vh7Var.k.media = messageMedia;
        rx1Var.getSendMessagesHelper().s(vh7Var, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.I1;
        long j = ((zs7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (dm3.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (dm3.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!kq7.w1(i3).C(bundle, zp3Var, null, null)) {
            return true;
        }
        e38.f(i3).k(e38.s, new Object[0]);
        q57.e0(i3).V1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        yw5 O = launchActivity.O();
        ((ActionBarLayout) O).U(new rx1(bundle), true, false);
        return true;
    }

    @Override
    public final boolean w(zp3 zp3Var) {
        return false;
    }

    public up1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}
