package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class hh2 extends do1 implements ex3 {
    public final ImageReceiver B0;
    public final le0 C0;
    public final int D0;
    public tz5 E0;
    public boolean F0;
    public boolean G0;

    public hh2(z6c z6cVar, Context context, boolean z) {
        super(z6cVar, context, z);
        this.B0 = new ImageReceiver(this);
        this.C0 = new le0((z6c) null);
        this.D0 = gx3.q(getCurrentAccount()).k();
    }

    @Override
    public final void E(Canvas canvas) {
        if (this.F0) {
            this.B0.g(canvas);
        }
    }

    @Override
    public final void S(String str) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        qh7 messageObject = getMessageObject();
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
            this.B0.Y(this.E0, "g", tz5.f(tL_photoStrippedSize, messageObject.n0), "50_50_b", this.C0, 0L, null, messageObject, 1);
            gx3.q(getCurrentAccount()).v(this);
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (z && this.F0) {
            float x = motionEvent.getX() - (this.M / 2.0f);
            float y = motionEvent.getY() - getPaddingTop();
            int action = motionEvent.getAction();
            ImageReceiver imageReceiver = this.B0;
            if (action == 0) {
                if (getDelegate() != null && imageReceiver.G(x, y)) {
                    this.G0 = true;
                    q();
                    return true;
                }
            } else if (this.G0) {
                int action2 = motionEvent.getAction();
                if (action2 != 1) {
                    if (action2 != 2) {
                        if (action2 == 3) {
                            k();
                            this.G0 = false;
                            return true;
                        }
                    } else if (!imageReceiver.G(x, y)) {
                        this.G0 = false;
                        return true;
                    }
                } else {
                    k();
                    this.G0 = false;
                    if (getDelegate() != null) {
                        getDelegate().r(this);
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
            return cn.M(10.0f) + cn.u;
        }
        return 0;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public ih7 getCurrentPosition() {
        return null;
    }

    @Override
    public ee2 getItemType() {
        return ee2.N;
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
        gx3.q(getCurrentAccount()).v(this);
        this.B0.J();
    }

    @Override
    public final void t(qh7 qh7Var, boolean z, boolean z2) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        ImageReceiver imageReceiver;
        gx3 q = gx3.q(getCurrentAccount());
        q.v(this);
        TLRPC.VideoSize videoSize = null;
        this.E0 = null;
        this.G0 = false;
        this.F0 = z;
        ImageReceiver imageReceiver2 = this.B0;
        imageReceiver2.e();
        imageReceiver2.y0 = true;
        imageReceiver2.k1 = null;
        if (!z) {
            imageReceiver2.M(0);
            imageReceiver2.f0(null);
            return;
        }
        imageReceiver2.p0(cn.u / 2);
        imageReceiver2.M(1);
        long E0 = qh7.E0(qh7Var.k);
        le0 le0Var = this.C0;
        le0Var.j(E0, null, null, null);
        if (qh7Var.k.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
            imageReceiver = imageReceiver2;
            imageReceiver.c0(null, null, le0Var, null, qh7Var, 0);
        } else {
            if (qh7Var.I1 == null) {
                int size = qh7Var.p0.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) qh7Var.p0.get(i);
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
            TLRPC.PhotoSize y = mk4.y(qh7Var.p0, 640, false, null, false);
            if (y != null) {
                TLRPC.Photo photo = qh7Var.k.action.photo;
                if (!photo.video_sizes.isEmpty()) {
                    boolean z3 = xwa.a;
                    if (ml6.e(2048)) {
                        TLRPC.VideoSize z4 = mk4.z(1000, photo.video_sizes);
                        if (!qh7Var.z0 && !q.c(4, z4.size)) {
                            this.E0 = tz5.j(z4, photo);
                            q.a(mk4.t(null, z4), qh7Var, this);
                        } else {
                            videoSize = z4;
                        }
                    }
                }
                if (videoSize != null) {
                    imageReceiver = imageReceiver2;
                    imageReceiver.Y(tz5.j(videoSize, photo), "g", tz5.f(tL_photoStrippedSize, qh7Var.n0), "50_50_b", qh7Var.I1, 0L, null, qh7Var, 1);
                } else {
                    imageReceiver = imageReceiver2;
                    imageReceiver.Y(tz5.f(y, qh7Var.n0), "150_150", tz5.f(tL_photoStrippedSize, qh7Var.n0), "50_50_b", qh7Var.I1, 0L, null, qh7Var, 1);
                }
            } else {
                imageReceiver = imageReceiver2;
                imageReceiver.f0(le0Var);
            }
        }
        imageReceiver.u0(!PhotoViewer.Q0(qh7Var), false);
    }

    @Override
    public final void u(CharSequence charSequence) {
        if (this.F0) {
            int i = cn.u;
            int textHeight = getTextHeight();
            float f = i;
            this.B0.h0((getLayoutWidth() - i) / 2.0f, cn.M(19.0f) + textHeight, f, f);
        }
    }

    @Override
    public final void G(boolean z) {
    }

    @Override
    public final void i(long j, long j2) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
