package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class nh4 extends gg8 {
    public final ci4 a;

    public nh4(ci4 ci4Var) {
        this.a = ci4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return xd6.s(((a77) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        a77 a77Var2;
        de0 de0Var;
        if (a77Var != null) {
            fu fuVar = this.a.b;
            int childCount = fuVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = fuVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof dna) {
                    dna dnaVar = (dna) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= dnaVar.e) {
                            a77Var2 = null;
                        } else {
                            a77Var2 = dnaVar.b[i4];
                        }
                        if (a77Var2 == null) {
                            break;
                        }
                        if (a77Var2.e1() == a77Var.e1()) {
                            if (i4 >= dnaVar.e) {
                                de0Var = null;
                            } else {
                                de0Var = dnaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = de0Var.getImageReceiver();
                            de0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof sia) {
                    sia siaVar = (sia) childAt;
                    if (siaVar.getMessage().e1() == a77Var.e1()) {
                        de0 imageView = siaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof gx2) {
                        gx2 gx2Var = (gx2) childAt;
                        a77 a77Var3 = (a77) gx2Var.getParentObject();
                        if (a77Var3 != null && a77Var3.e1() == a77Var.e1()) {
                            photoImage = gx2Var.getPhotoImage();
                            gx2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    ng8 ng8Var = new ng8();
                    ng8Var.b = iArr[0];
                    ng8Var.c = iArr[1];
                    ng8Var.d = fuVar;
                    fuVar.getLocationInWindow(iArr);
                    ng8Var.n = -iArr[1];
                    ng8Var.a = photoImage;
                    ng8Var.o = false;
                    ng8Var.h = photoImage.z();
                    ng8Var.e = ng8Var.a.p();
                    ng8Var.d.getLocationInWindow(iArr);
                    ng8Var.j = 0;
                    if (PhotoViewer.P0(a77Var) && (pinnedHeader = fuVar.getPinnedHeader()) != null) {
                        if (childAt instanceof sia) {
                            i2 = hl.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - ng8Var.c;
                        if (i5 > childAt.getHeight()) {
                            fuVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return ng8Var;
                        }
                        int height = ng8Var.c - fuVar.getHeight();
                        if (childAt instanceof sia) {
                            height -= hl.M(8.0f);
                        }
                        if (height >= 0) {
                            fuVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return ng8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        ci4 ci4Var = this.a;
        if (!ci4Var.O) {
            ci4Var.h(ci4Var.F, ci4Var.G, ci4Var.I, ci4Var.H, ci4Var.E, ci4Var.K, ci4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return ci4.c((a77) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.P;
    }
}
