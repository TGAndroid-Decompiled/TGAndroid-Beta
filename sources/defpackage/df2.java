package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class df2 extends im1 implements mt3 {
    public final int A0;
    public gu5 B0;
    public boolean C0;
    public boolean D0;
    public final ImageReceiver y0;
    public final ad0 z0;

    public df2(k0c k0cVar, Context context, boolean z) {
        super(k0cVar, context, z);
        this.y0 = new ImageReceiver(this);
        this.z0 = new ad0((k0c) null);
        this.A0 = ot3.q(getCurrentAccount()).k();
    }

    @Override
    public final void H(Canvas canvas) {
        if (this.C0) {
            this.y0.g(canvas);
        }
    }

    @Override
    public final void N(String str) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        fc7 messageObject = getMessageObject();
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
            this.y0.X(this.B0, "g", gu5.f(tL_photoStrippedSize, messageObject.n0), "50_50_b", this.z0, 0L, null, messageObject, 1);
            ot3.q(getCurrentAccount()).v(this);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent, boolean z) {
        if (z && this.C0) {
            float x = motionEvent.getX() - (this.J / 2.0f);
            float y = motionEvent.getY() - getPaddingTop();
            int action = motionEvent.getAction();
            ImageReceiver imageReceiver = this.y0;
            if (action == 0) {
                if (getDelegate() != null && imageReceiver.G(x, y)) {
                    this.D0 = true;
                    t();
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
                    } else if (!imageReceiver.G(x, y)) {
                        this.D0 = false;
                        return true;
                    }
                } else {
                    n();
                    this.D0 = false;
                    if (getDelegate() != null) {
                        getDelegate().n(this);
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
                return Math.max((this.J / 2) + ((int) imageReceiver.v()), boundsRight);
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
    public xb7 getCurrentPosition() {
        return null;
    }

    @Override
    public ac2 getItemType() {
        return ac2.K;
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
        this.y0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ot3.q(getCurrentAccount()).v(this);
        this.y0.J();
    }

    @Override
    public final void u(fc7 fc7Var, boolean z, boolean z2) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        ImageReceiver imageReceiver;
        ot3 q = ot3.q(getCurrentAccount());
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
            imageReceiver2.M(0);
            imageReceiver2.e0(null);
            return;
        }
        imageReceiver2.o0(bm.u / 2);
        imageReceiver2.M(1);
        long E0 = fc7.E0(fc7Var.k);
        ad0 ad0Var = this.z0;
        ad0Var.j(E0, null, null, null);
        if (fc7Var.k.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
            imageReceiver = imageReceiver2;
            imageReceiver.b0(null, null, ad0Var, null, fc7Var, 0);
        } else {
            if (fc7Var.I1 == null) {
                int size = fc7Var.p0.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) fc7Var.p0.get(i);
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
            TLRPC.PhotoSize y = uf4.y(fc7Var.p0, 640, false, null, false);
            if (y != null) {
                TLRPC.Photo photo = fc7Var.k.action.photo;
                if (!photo.video_sizes.isEmpty()) {
                    boolean z3 = hqa.a;
                    if (nf6.e(2048)) {
                        TLRPC.VideoSize z4 = uf4.z(1000, photo.video_sizes);
                        if (!fc7Var.z0 && !q.c(4, z4.size)) {
                            this.B0 = gu5.j(z4, photo);
                            q.a(uf4.t(null, z4), fc7Var, this);
                        } else {
                            videoSize = z4;
                        }
                    }
                }
                if (videoSize != null) {
                    imageReceiver = imageReceiver2;
                    imageReceiver.X(gu5.j(videoSize, photo), "g", gu5.f(tL_photoStrippedSize, fc7Var.n0), "50_50_b", fc7Var.I1, 0L, null, fc7Var, 1);
                } else {
                    imageReceiver = imageReceiver2;
                    imageReceiver.X(gu5.f(y, fc7Var.n0), "150_150", gu5.f(tL_photoStrippedSize, fc7Var.n0), "50_50_b", fc7Var.I1, 0L, null, fc7Var, 1);
                }
            } else {
                imageReceiver = imageReceiver2;
                imageReceiver.e0(ad0Var);
            }
        }
        imageReceiver.t0(!PhotoViewer.Q0(fc7Var), false);
    }

    @Override
    public final void v(CharSequence charSequence) {
        if (this.C0) {
            int i = bm.u;
            int textHeight = getTextHeight();
            float f = i;
            this.y0.g0((getLayoutWidth() - i) / 2.0f, bm.M(19.0f) + textHeight, f, f);
        }
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void h(long j, long j2) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
