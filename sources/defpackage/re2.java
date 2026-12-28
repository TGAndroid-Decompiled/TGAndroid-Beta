package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class re2 extends om1 implements yt3 {
    public final ImageReceiver B0;
    public final sd0 C0;
    public final int D0;
    public yt5 E0;
    public boolean F0;
    public boolean G0;

    public re2(wie wieVar, Context context, boolean z) {
        super(wieVar, context, z);
        this.B0 = new ImageReceiver(this);
        this.C0 = new sd0((wie) null);
        this.D0 = au3.q(getCurrentAccount()).k();
    }

    @Override
    public final void E(Canvas canvas) {
        if (this.F0) {
            this.B0.g(canvas);
        }
    }

    @Override
    public final void T(String str) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        xa7 messageObject = getMessageObject();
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
            this.B0.X(this.E0, "g", yt5.f(tL_photoStrippedSize, messageObject.n0), "50_50_b", this.C0, 0L, null, messageObject, 1);
            au3.q(getCurrentAccount()).v(this);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent, boolean z) {
        if (z && this.F0) {
            float x = motionEvent.getX() - (this.M / 2.0f);
            float y = motionEvent.getY() - getPaddingTop();
            int action = motionEvent.getAction();
            ImageReceiver imageReceiver = this.B0;
            if (action == 0) {
                if (getDelegate() != null && imageReceiver.G(x, y)) {
                    this.G0 = true;
                    t();
                    return true;
                }
            } else if (this.G0) {
                int action2 = motionEvent.getAction();
                if (action2 != 1) {
                    if (action2 != 2) {
                        if (action2 == 3) {
                            m();
                            this.G0 = false;
                            return true;
                        }
                    } else if (!imageReceiver.G(x, y)) {
                        this.G0 = false;
                        return true;
                    }
                } else {
                    m();
                    this.G0 = false;
                    if (getDelegate() != null) {
                        getDelegate().q(this);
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
            return nm.M(10.0f) + nm.u;
        }
        return 0;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public oa7 getCurrentPosition() {
        return null;
    }

    @Override
    public ub2 getItemType() {
        return ub2.N;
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
        au3.q(getCurrentAccount()).v(this);
        this.B0.J();
    }

    @Override
    public final void u(xa7 xa7Var, boolean z, boolean z2) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        ImageReceiver imageReceiver;
        au3 q = au3.q(getCurrentAccount());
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
            imageReceiver2.e0(null);
            return;
        }
        imageReceiver2.o0(nm.u / 2);
        imageReceiver2.M(1);
        long E0 = xa7.E0(xa7Var.k);
        sd0 sd0Var = this.C0;
        sd0Var.j(E0, null, null, null);
        if (xa7Var.k.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
            imageReceiver = imageReceiver2;
            imageReceiver.b0(null, null, sd0Var, null, xa7Var, 0);
        } else {
            if (xa7Var.I1 == null) {
                int size = xa7Var.p0.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) xa7Var.p0.get(i);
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
            TLRPC.PhotoSize y = og4.y(xa7Var.p0, 640, false, null, false);
            if (y != null) {
                TLRPC.Photo photo = xa7Var.k.action.photo;
                if (!photo.video_sizes.isEmpty()) {
                    boolean z3 = fna.a;
                    if (crh.e(2048)) {
                        TLRPC.VideoSize z4 = og4.z(1000, photo.video_sizes);
                        if (!xa7Var.z0 && !q.c(4, z4.size)) {
                            this.E0 = yt5.j(z4, photo);
                            q.a(og4.t(null, z4), xa7Var, this);
                        } else {
                            videoSize = z4;
                        }
                    }
                }
                if (videoSize != null) {
                    imageReceiver = imageReceiver2;
                    imageReceiver.X(yt5.j(videoSize, photo), "g", yt5.f(tL_photoStrippedSize, xa7Var.n0), "50_50_b", xa7Var.I1, 0L, null, xa7Var, 1);
                } else {
                    imageReceiver = imageReceiver2;
                    imageReceiver.X(yt5.f(y, xa7Var.n0), "150_150", yt5.f(tL_photoStrippedSize, xa7Var.n0), "50_50_b", xa7Var.I1, 0L, null, xa7Var, 1);
                }
            } else {
                imageReceiver = imageReceiver2;
                imageReceiver.e0(sd0Var);
            }
        }
        imageReceiver.t0(!PhotoViewer.Q0(xa7Var), false);
    }

    @Override
    public final void v(CharSequence charSequence) {
        if (this.F0) {
            int i = nm.u;
            int textHeight = getTextHeight();
            float f = i;
            this.B0.g0((getLayoutWidth() - i) / 2.0f, nm.M(19.0f) + textHeight, f, f);
        }
    }

    @Override
    public final void H(boolean z) {
    }

    @Override
    public final void j(long j, long j2) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
