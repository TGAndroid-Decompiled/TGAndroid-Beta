package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class df2 extends lm1 implements it3 {
    public final int A0;
    public st5 B0;
    public boolean C0;
    public boolean D0;
    public final ImageReceiver y0;
    public final ad0 z0;

    public df2(yxb yxbVar, Context context, boolean z) {
        super(yxbVar, context, z);
        this.y0 = new ImageReceiver(this);
        this.z0 = new ad0((yxb) null);
        this.A0 = kt3.q(getCurrentAccount()).k();
    }

    @Override
    public final void I(Canvas canvas) {
        if (this.C0) {
            this.y0.h(canvas, null);
        }
    }

    @Override
    public final void O(String str) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        ab7 messageObject = getMessageObject();
        if (messageObject != null && this.C0 && this.B0 != null) {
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
            this.y0.Z(this.B0, "g", st5.f(tL_photoStrippedSize, messageObject.n0), "50_50_b", this.z0, 0L, null, messageObject, 1);
            kt3.q(getCurrentAccount()).v(this);
        }
    }

    @Override
    public final boolean a0(MotionEvent motionEvent, boolean z) {
        if (z && this.C0) {
            float x = motionEvent.getX() - (this.J / 2.0f);
            float y = motionEvent.getY() - getPaddingTop();
            int action = motionEvent.getAction();
            ImageReceiver imageReceiver = this.y0;
            if (action == 0) {
                if (getDelegate() != null && imageReceiver.H(x, y)) {
                    this.D0 = true;
                    v();
                    return true;
                }
            } else if (this.D0) {
                int action2 = motionEvent.getAction();
                if (action2 != 1) {
                    if (action2 != 2) {
                        if (action2 == 3) {
                            n();
                            this.D0 = false;
                            return true;
                        }
                    } else if (!imageReceiver.H(x, y)) {
                        this.D0 = false;
                        return true;
                    }
                } else {
                    n();
                    this.D0 = false;
                    if (getDelegate() != null) {
                        getDelegate().s(this);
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
        if (this.C0) {
            ImageReceiver imageReceiver = this.y0;
            if (imageReceiver.R0) {
                return Math.min((this.J / 2) + ((int) imageReceiver.L0), boundsLeft);
            }
        }
        return boundsLeft;
    }

    @Override
    public int getBoundsRight() {
        int boundsRight = super.getBoundsRight();
        if (this.C0) {
            ImageReceiver imageReceiver = this.y0;
            if (imageReceiver.R0) {
                return Math.max((this.J / 2) + ((int) imageReceiver.w()), boundsRight);
            }
        }
        return boundsRight;
    }

    @Override
    public int getCardExtraHeight() {
        if (this.C0) {
            return bm.M(10.0f) + bm.u;
        }
        return 0;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public sa7 getCurrentPosition() {
        return null;
    }

    @Override
    public bc2 getItemType() {
        return bc2.K;
    }

    @Override
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override
    public int getObserverTag() {
        return this.A0;
    }

    @Override
    public ImageReceiver getPhotoImage() {
        return this.y0;
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y0.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kt3.q(getCurrentAccount()).v(this);
        this.y0.K();
    }

    @Override
    public final void w(ab7 ab7Var, boolean z, boolean z2) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        ImageReceiver imageReceiver;
        kt3 q = kt3.q(getCurrentAccount());
        q.v(this);
        TLRPC.VideoSize videoSize = null;
        this.B0 = null;
        this.D0 = false;
        this.C0 = z;
        ImageReceiver imageReceiver2 = this.y0;
        imageReceiver2.e();
        imageReceiver2.v0 = true;
        imageReceiver2.h1 = null;
        if (!z) {
            imageReceiver2.N(0);
            imageReceiver2.g0(null);
            return;
        }
        imageReceiver2.q0(bm.u / 2);
        imageReceiver2.N(1);
        long B0 = ab7.B0(ab7Var.k);
        ad0 ad0Var = this.z0;
        ad0Var.j(B0, null, null, null);
        if (ab7Var.k.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
            imageReceiver = imageReceiver2;
            imageReceiver.d0(null, null, ad0Var, null, ab7Var, 0);
        } else {
            if (ab7Var.I1 == null) {
                int size = ab7Var.p0.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) ab7Var.p0.get(i);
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
            TLRPC.PhotoSize x = wf4.x(ab7Var.p0, 640, false, null, false);
            if (x != null) {
                TLRPC.Photo photo = ab7Var.k.action.photo;
                if (!photo.video_sizes.isEmpty()) {
                    boolean z3 = goa.a;
                    if (ye6.e(2048)) {
                        TLRPC.VideoSize y = wf4.y(1000, photo.video_sizes);
                        if (!ab7Var.z0 && !q.c(4, y.size)) {
                            this.B0 = st5.j(y, photo);
                            q.a(wf4.s(null, y), ab7Var, this);
                        } else {
                            videoSize = y;
                        }
                    }
                }
                if (videoSize != null) {
                    imageReceiver = imageReceiver2;
                    imageReceiver.Z(st5.j(videoSize, photo), "g", st5.f(tL_photoStrippedSize, ab7Var.n0), "50_50_b", ab7Var.I1, 0L, null, ab7Var, 1);
                } else {
                    imageReceiver = imageReceiver2;
                    imageReceiver.Z(st5.f(x, ab7Var.n0), "150_150", st5.f(tL_photoStrippedSize, ab7Var.n0), "50_50_b", ab7Var.I1, 0L, null, ab7Var, 1);
                }
            } else {
                imageReceiver = imageReceiver2;
                imageReceiver.g0(ad0Var);
            }
        }
        imageReceiver.v0(!PhotoViewer.P0(ab7Var), false);
    }

    @Override
    public final void y(CharSequence charSequence) {
        if (this.C0) {
            int i = bm.u;
            int textHeight = getTextHeight();
            float f = i;
            this.y0.i0((getLayoutWidth() - i) / 2.0f, bm.M(19.0f) + textHeight, f, f);
        }
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void i(long j, long j2) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
