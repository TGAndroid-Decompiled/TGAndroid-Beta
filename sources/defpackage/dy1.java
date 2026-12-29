package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class dy1 extends f02 {
    public final byte C0 = 0;
    public final ChatActivityEnterView D0;

    public dy1(ChatActivityEnterView chatActivityEnterView, Context context, ule uleVar) {
        super(2131231511, uleVar, context, true);
        this.D0 = chatActivityEnterView;
    }

    @Override
    public final boolean b() {
        switch (this.C0) {
            case 0:
                return this.D0.e();
            default:
                return super.b();
        }
    }

    @Override
    public final boolean c() {
        byte b = this.C0;
        ChatActivityEnterView chatActivityEnterView = this.D0;
        switch (b) {
            case 0:
                if (!chatActivityEnterView.e() && chatActivityEnterView.K0 == Integer.MAX_VALUE) {
                    return true;
                }
                return false;
            default:
                return !chatActivityEnterView.i4;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.C0) {
            case 0:
                if (!this.D0.G7) {
                    super.draw(canvas);
                    return;
                }
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final boolean f() {
        switch (this.C0) {
            case 0:
                be7 be7Var = this.D0.P0;
                if ((be7Var != null && !be7Var.x0) || this.w > 0) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    @Override
    public final boolean j() {
        switch (this.C0) {
            case 0:
                return this.D0.l6;
            default:
                return super.j();
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.C0) {
            case 0:
                super.setAlpha(f);
                float f2 = ChatActivityEnterView.s9;
                this.D0.y2();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    public dy1(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, ule uleVar) {
        super(i, uleVar, activity, true);
        this.D0 = chatActivityEnterView;
    }
}
