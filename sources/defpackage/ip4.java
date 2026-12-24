package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class ip4 extends wt8 {
    public final xp4 a;

    public ip4(xp4 xp4Var) {
        this.a = xp4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return xo6.s(((fi7) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        fi7 fi7Var2;
        yg0 yg0Var;
        if (fi7Var != null) {
            ew ewVar = this.a.b;
            int childCount = ewVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = ewVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof e2b) {
                    e2b e2bVar = (e2b) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= e2bVar.e) {
                            fi7Var2 = null;
                        } else {
                            fi7Var2 = e2bVar.b[i4];
                        }
                        if (fi7Var2 == null) {
                            break;
                        }
                        if (fi7Var2.i1() == fi7Var.i1()) {
                            if (i4 >= e2bVar.e) {
                                yg0Var = null;
                            } else {
                                yg0Var = e2bVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                            yg0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof aya) {
                    aya ayaVar = (aya) childAt;
                    if (ayaVar.getMessage().i1() == fi7Var.i1()) {
                        yg0 imageView = ayaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof t13) {
                        t13 t13Var = (t13) childAt;
                        fi7 fi7Var3 = (fi7) t13Var.getParentObject();
                        if (fi7Var3 != null && fi7Var3.i1() == fi7Var.i1()) {
                            photoImage = t13Var.getPhotoImage();
                            t13Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    du8 du8Var = new du8();
                    du8Var.b = iArr[0];
                    du8Var.c = iArr[1];
                    du8Var.d = ewVar;
                    ewVar.getLocationInWindow(iArr);
                    du8Var.n = -iArr[1];
                    du8Var.a = photoImage;
                    du8Var.o = false;
                    du8Var.h = photoImage.y();
                    du8Var.e = du8Var.a.o();
                    du8Var.d.getLocationInWindow(iArr);
                    du8Var.j = 0;
                    if (PhotoViewer.Q0(fi7Var) && (pinnedHeader = ewVar.getPinnedHeader()) != null) {
                        if (childAt instanceof aya) {
                            i2 = cn.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - du8Var.c;
                        if (i5 > childAt.getHeight()) {
                            ewVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return du8Var;
                        }
                        int height = du8Var.c - ewVar.getHeight();
                        if (childAt instanceof aya) {
                            height -= cn.M(8.0f);
                        }
                        if (height >= 0) {
                            ewVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return du8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        xp4 xp4Var = this.a;
        if (!xp4Var.R) {
            xp4Var.h(xp4Var.I, xp4Var.J, xp4Var.L, xp4Var.K, xp4Var.H, xp4Var.N, xp4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return xp4.c((fi7) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.S;
    }
}
