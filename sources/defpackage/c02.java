package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class c02 extends e22 {
    public final byte C0 = 0;
    public final ChatActivityEnterView D0;

    public c02(ChatActivityEnterView chatActivityEnterView, Context context, z6c z6cVar) {
        super(2131231511, z6cVar, context, true);
        this.D0 = chatActivityEnterView;
    }

    @Override
    public final boolean b() {
        switch (this.C0) {
            case 0:
                return this.D0.d();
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
                if (!chatActivityEnterView.d() && chatActivityEnterView.K0 == Integer.MAX_VALUE) {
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
                qj7 qj7Var = this.D0.P0;
                if ((qj7Var != null && !qj7Var.x0) || this.w > 0) {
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

    public c02(ChatActivityEnterView chatActivityEnterView, Activity activity, int i, z6c z6cVar) {
        super(i, z6cVar, activity, true);
        this.D0 = chatActivityEnterView;
    }
}
