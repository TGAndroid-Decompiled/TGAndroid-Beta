package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class gp4 extends ws8 {
    public final vp4 a;

    public gp4(vp4 vp4Var) {
        this.a = vp4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return uo6.s(((qh7) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        qh7 qh7Var2;
        yg0 yg0Var;
        if (qh7Var != null) {
            ew ewVar = this.a.b;
            int childCount = ewVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = ewVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof e1b) {
                    e1b e1bVar = (e1b) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= e1bVar.e) {
                            qh7Var2 = null;
                        } else {
                            qh7Var2 = e1bVar.b[i4];
                        }
                        if (qh7Var2 == null) {
                            break;
                        }
                        if (qh7Var2.i1() == qh7Var.i1()) {
                            if (i4 >= e1bVar.e) {
                                yg0Var = null;
                            } else {
                                yg0Var = e1bVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                            yg0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof zwa) {
                    zwa zwaVar = (zwa) childAt;
                    if (zwaVar.getMessage().i1() == qh7Var.i1()) {
                        yg0 imageView = zwaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof r13) {
                        r13 r13Var = (r13) childAt;
                        qh7 qh7Var3 = (qh7) r13Var.getParentObject();
                        if (qh7Var3 != null && qh7Var3.i1() == qh7Var.i1()) {
                            photoImage = r13Var.getPhotoImage();
                            r13Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    dt8 dt8Var = new dt8();
                    dt8Var.b = iArr[0];
                    dt8Var.c = iArr[1];
                    dt8Var.d = ewVar;
                    ewVar.getLocationInWindow(iArr);
                    dt8Var.n = -iArr[1];
                    dt8Var.a = photoImage;
                    dt8Var.o = false;
                    dt8Var.h = photoImage.y();
                    dt8Var.e = dt8Var.a.o();
                    dt8Var.d.getLocationInWindow(iArr);
                    dt8Var.j = 0;
                    if (PhotoViewer.Q0(qh7Var) && (pinnedHeader = ewVar.getPinnedHeader()) != null) {
                        if (childAt instanceof zwa) {
                            i2 = cn.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - dt8Var.c;
                        if (i5 > childAt.getHeight()) {
                            ewVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return dt8Var;
                        }
                        int height = dt8Var.c - ewVar.getHeight();
                        if (childAt instanceof zwa) {
                            height -= cn.M(8.0f);
                        }
                        if (height >= 0) {
                            ewVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return dt8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        vp4 vp4Var = this.a;
        if (!vp4Var.R) {
            vp4Var.h(vp4Var.I, vp4Var.J, vp4Var.L, vp4Var.K, vp4Var.H, vp4Var.N, vp4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return vp4.c((qh7) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.S;
    }
}
