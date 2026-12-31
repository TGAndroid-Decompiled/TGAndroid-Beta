package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class id2 extends wl1 implements js3 {
    public final ImageReceiver B0;
    public final nd0 C0;
    public final int D0;
    public tq5 E0;
    public boolean F0;
    public boolean G0;

    public id2(wue wueVar, Context context, boolean z) {
        super(wueVar, context, z);
        this.B0 = new ImageReceiver(this);
        this.C0 = new nd0((wue) null);
        this.D0 = ls3.q(getCurrentAccount()).k();
    }

    @Override
    public final void C(Canvas canvas) {
        if (this.F0) {
            this.B0.g(canvas);
        }
    }

    @Override
    public final void S(String str) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        z77 messageObject = getMessageObject();
        if (messageObject != null && this.F0 && this.E0 != null) {
            int size = messageObject.p0.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) messageObject.p0.get(i);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        tL_photoStrippedSize = (TLRPC.TL_photoStrippedSize) photoSize;
                        break;
                    }
                    i++;
                } else {
                    tL_photoStrippedSize = null;
                    break;
                }
            }
            this.B0.X(this.E0, "g", tq5.f(tL_photoStrippedSize, messageObject.n0), "50_50_b", this.C0, 0L, null, messageObject, 1);
            ls3.q(getCurrentAccount()).v(this);
        }
    }

    @Override
    public final boolean Y(MotionEvent motionEvent, boolean z) {
        if (z && this.F0) {
            float x = motionEvent.getX() - (this.M / 2.0f);
            float y = motionEvent.getY() - getPaddingTop();
            int action = motionEvent.getAction();
            ImageReceiver imageReceiver = this.B0;
            if (action == 0) {
                if (getDelegate() != null && imageReceiver.G(x, y)) {
                    this.G0 = true;
                    s();
                    return true;
                }
            } else if (this.G0) {
                int action2 = motionEvent.getAction();
                if (action2 != 1) {
                    if (action2 != 2) {
                        if (action2 == 3) {
                            n();
                            this.G0 = false;
                            return true;
                        }
                    } else if (!imageReceiver.G(x, y)) {
                        this.G0 = false;
                        return true;
                    }
                } else {
                    n();
                    this.G0 = false;
                    if (getDelegate() != null) {
                        getDelegate().p(this);
                        playSoundEffect(0);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public int getBoundsLeft() {
        int boundsLeft = super.getBoundsLeft();
        if (this.F0) {
            ImageReceiver imageReceiver = this.B0;
            if (imageReceiver.U0) {
                return Math.min((this.M / 2) + ((int) imageReceiver.O0), boundsLeft);
            }
        }
        return boundsLeft;
    }

    @Override
    public int getBoundsRight() {
        int boundsRight = super.getBoundsRight();
        if (this.F0) {
            ImageReceiver imageReceiver = this.B0;
            if (imageReceiver.U0) {
                return Math.max((this.M / 2) + ((int) imageReceiver.v()), boundsRight);
            }
        }
        return boundsRight;
    }

    @Override
    public int getCardExtraHeight() {
        if (this.F0) {
            return pm.M(10.0f) + pm.u;
        }
        return 0;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public r77 getCurrentPosition() {
        return null;
    }

    @Override
    public na2 getItemType() {
        return na2.N;
    }

    @Override
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override
    public int getObserverTag() {
        return this.D0;
    }

    @Override
    public ImageReceiver getPhotoImage() {
        return this.B0;
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ls3.q(getCurrentAccount()).v(this);
        this.B0.J();
    }

    @Override
    public final void t(z77 z77Var, boolean z, boolean z2) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        ImageReceiver imageReceiver;
        ls3 q = ls3.q(getCurrentAccount());
        q.v(this);
        dbd dbdVar = null;
        this.E0 = null;
        this.G0 = false;
        this.F0 = z;
        ImageReceiver imageReceiver2 = this.B0;
        imageReceiver2.e();
        imageReceiver2.y0 = true;
        imageReceiver2.k1 = null;
        if (!z) {
            imageReceiver2.M(0);
            imageReceiver2.e0(null);
            return;
        }
        imageReceiver2.o0(pm.u / 2);
        imageReceiver2.M(1);
        long E0 = z77.E0(z77Var.k);
        nd0 nd0Var = this.C0;
        nd0Var.j(E0, null, null, null);
        if (z77Var.k.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
            imageReceiver = imageReceiver2;
            imageReceiver.b0(null, null, nd0Var, null, z77Var, 0);
        } else {
            if (z77Var.I1 == null) {
                int size = z77Var.p0.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) z77Var.p0.get(i);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            tL_photoStrippedSize = (TLRPC.TL_photoStrippedSize) photoSize;
                            break;
                        }
                        i++;
                    } else {
                        tL_photoStrippedSize = null;
                        break;
                    }
                }
            } else {
                tL_photoStrippedSize = null;
            }
            TLRPC.PhotoSize y = le4.y(z77Var.p0, 640, false, null, false);
            if (y != null) {
                TLRPC.Photo photo = z77Var.k.action.photo;
                if (!photo.video_sizes.isEmpty()) {
                    boolean z3 = oia.a;
                    if (a3i.e(2048)) {
                        dbd z4 = le4.z(1000, photo.video_sizes);
                        if (!z77Var.z0 && !q.c(4, z4.size)) {
                            this.E0 = tq5.h(z4, photo);
                            q.a(le4.t(null, z4), z77Var, this);
                        } else {
                            dbdVar = z4;
                        }
                    }
                }
                if (dbdVar != null) {
                    imageReceiver = imageReceiver2;
                    imageReceiver.X(tq5.h(dbdVar, photo), "g", tq5.f(tL_photoStrippedSize, z77Var.n0), "50_50_b", z77Var.I1, 0L, null, z77Var, 1);
                } else {
                    imageReceiver = imageReceiver2;
                    imageReceiver.X(tq5.f(y, z77Var.n0), "150_150", tq5.f(tL_photoStrippedSize, z77Var.n0), "50_50_b", z77Var.I1, 0L, null, z77Var, 1);
                }
            } else {
                imageReceiver = imageReceiver2;
                imageReceiver.e0(nd0Var);
            }
        }
        imageReceiver.t0(!PhotoViewer.P0(z77Var), false);
    }

    @Override
    public final void u(CharSequence charSequence) {
        if (this.F0) {
            int i = pm.u;
            int textHeight = getTextHeight();
            float f = i;
            this.B0.g0((getLayoutWidth() - i) / 2.0f, pm.M(19.0f) + textHeight, f, f);
        }
    }

    @Override
    public final void G(boolean z) {
    }

    @Override
    public final void i(long j, long j2) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
