package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class dy1 extends c02 {
    public final ChatActivityEnterView A0;
    public final byte z0 = 0;

    public dy1(ChatActivityEnterView chatActivityEnterView, Context context, hvb hvbVar) {
        super(2131231508, hvbVar, context, true);
        this.A0 = chatActivityEnterView;
    }

    @Override
    public final boolean b() {
        switch (this.z0) {
            case 0:
                return this.A0.c();
            default:
                return super.b();
        }
    }

    @Override
    public final boolean c() {
        byte b = this.z0;
        ChatActivityEnterView chatActivityEnterView = this.A0;
        switch (b) {
            case 0:
                if (!chatActivityEnterView.c() && chatActivityEnterView.H0 == Integer.MAX_VALUE) {
                    return true;
                }
                return false;
            default:
                return !chatActivityEnterView.f4;
        }
    }

    @Override
    public final boolean d() {
        switch (this.z0) {
            case 0:
                eb7 eb7Var = this.A0.M0;
                if ((eb7Var != null && !eb7Var.u0) || this.w > 0) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    @Override
    public final boolean j() {
        switch (this.z0) {
            case 0:
                return this.A0.j6;
            default:
                return super.j();
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.z0) {
            case 0:
                super.setAlpha(f);
                int i = ChatActivityEnterView.Y7;
                this.A0.p2();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    public dy1(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, hvb hvbVar) {
        super(i, hvbVar, activity, true);
        this.A0 = chatActivityEnterView;
    }
}
