package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_appendTodoList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class do1 implements is8, im3 {
    public final boolean a;
    public final int b;
    public final Object c;
    public final Object d;

    public do1(zv1 zv1Var, boolean z, fc7 fc7Var, int i) {
        this.c = zv1Var;
        this.a = z;
        this.d = fc7Var;
        this.b = i;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        int i;
        zv1 zv1Var = (zv1) this.c;
        fc7 fc7Var = (fc7) this.d;
        if (this.a) {
            TLMethod_messages_appendTodoList tLMethod_messages_appendTodoList = new TLMethod_messages_appendTodoList();
            tLMethod_messages_appendTodoList.peer = zv1Var.getMessagesController().l1(fc7.E0(fc7Var.k));
            tLMethod_messages_appendTodoList.msg_id = fc7Var.i1();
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
                    TLRPC.TodoItem todoItem = tL_messageMediaToDo.todo.list.get(i);
                    if (todoItem.id <= i3) {
                        todoItem.id = i3 + 1;
                    }
                    tLMethod_messages_appendTodoList.list.add(todoItem);
                    i3 = Math.max(i3, todoItem.id);
                    i++;
                }
                TLRPC.MessageMedia messageMedia2 = fc7Var.k.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                    tL_messageMediaToDo.completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
                }
            }
            fc7Var.k.media = messageMedia;
            zv1Var.getConnectionsManager().sendRequest(tLMethod_messages_appendTodoList, null);
            return;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia3 = fc7Var.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia3).completions;
            }
        }
        fc7Var.k.media = messageMedia;
        zv1Var.getSendMessagesHelper().s(fc7Var, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.G1;
        long j = ((dn7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (qi3.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (qi3.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!pk7.u1(i3).C(bundle, om3Var, null, null)) {
            return true;
        }
        xw7.f(i3).k(xw7.s, new Object[0]);
        uz6.e0(i3).V1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        tr5 O = launchActivity.O();
        ((ActionBarLayout) O).T(new zv1(bundle), true, false);
        return true;
    }

    @Override
    public final boolean t(om3 om3Var) {
        return false;
    }

    public do1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}
