package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class qh4 extends if8 {
    public final fi4 a;

    public qh4(fi4 fi4Var) {
        this.a = fi4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return nd6.s(((s67) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        s67 s67Var2;
        df0 df0Var;
        if (s67Var != null) {
            fv fvVar = this.a.b;
            int childCount = fvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = fvVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof ema) {
                    ema emaVar = (ema) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= emaVar.e) {
                            s67Var2 = null;
                        } else {
                            s67Var2 = emaVar.b[i4];
                        }
                        if (s67Var2 == null) {
                            break;
                        }
                        if (s67Var2.e1() == s67Var.e1()) {
                            if (i4 >= emaVar.e) {
                                df0Var = null;
                            } else {
                                df0Var = emaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = df0Var.getImageReceiver();
                            df0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof tha) {
                    tha thaVar = (tha) childAt;
                    if (thaVar.getMessage().e1() == s67Var.e1()) {
                        df0 imageView = thaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof by2) {
                        by2 by2Var = (by2) childAt;
                        s67 s67Var3 = (s67) by2Var.getParentObject();
                        if (s67Var3 != null && s67Var3.e1() == s67Var.e1()) {
                            photoImage = by2Var.getPhotoImage();
                            by2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    pf8 pf8Var = new pf8();
                    pf8Var.b = iArr[0];
                    pf8Var.c = iArr[1];
                    pf8Var.d = fvVar;
                    fvVar.getLocationInWindow(iArr);
                    pf8Var.n = -iArr[1];
                    pf8Var.a = photoImage;
                    pf8Var.o = false;
                    pf8Var.h = photoImage.z();
                    pf8Var.e = pf8Var.a.p();
                    pf8Var.d.getLocationInWindow(iArr);
                    pf8Var.j = 0;
                    if (PhotoViewer.P0(s67Var) && (pinnedHeader = fvVar.getPinnedHeader()) != null) {
                        if (childAt instanceof tha) {
                            i2 = hm.L(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - pf8Var.c;
                        if (i5 > childAt.getHeight()) {
                            fvVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return pf8Var;
                        }
                        int height = pf8Var.c - fvVar.getHeight();
                        if (childAt instanceof tha) {
                            height -= hm.L(8.0f);
                        }
                        if (height >= 0) {
                            fvVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return pf8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        fi4 fi4Var = this.a;
        if (!fi4Var.O) {
            fi4Var.h(fi4Var.F, fi4Var.G, fi4Var.I, fi4Var.H, fi4Var.E, fi4Var.K, fi4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return fi4.c((s67) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.P;
    }
}
