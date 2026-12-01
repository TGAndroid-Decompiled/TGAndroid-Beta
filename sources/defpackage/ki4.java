package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class ki4 extends hh8 {
    public final zi4 a;

    public ki4(zi4 zi4Var) {
        this.a = zi4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return ue6.s(((z77) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final oh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        z77 z77Var2;
        ne0 ne0Var;
        if (z77Var != null) {
            eu euVar = this.a.b;
            int childCount = euVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = euVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof goa) {
                    goa goaVar = (goa) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= goaVar.e) {
                            z77Var2 = null;
                        } else {
                            z77Var2 = goaVar.b[i4];
                        }
                        if (z77Var2 == null) {
                            break;
                        }
                        if (z77Var2.e1() == z77Var.e1()) {
                            if (i4 >= goaVar.e) {
                                ne0Var = null;
                            } else {
                                ne0Var = goaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                            ne0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof uja) {
                    uja ujaVar = (uja) childAt;
                    if (ujaVar.getMessage().e1() == z77Var.e1()) {
                        ne0 imageView = ujaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof zx2) {
                        zx2 zx2Var = (zx2) childAt;
                        z77 z77Var3 = (z77) zx2Var.getParentObject();
                        if (z77Var3 != null && z77Var3.e1() == z77Var.e1()) {
                            photoImage = zx2Var.getPhotoImage();
                            zx2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    oh8 oh8Var = new oh8();
                    oh8Var.b = iArr[0];
                    oh8Var.c = iArr[1];
                    oh8Var.d = euVar;
                    euVar.getLocationInWindow(iArr);
                    oh8Var.n = -iArr[1];
                    oh8Var.a = photoImage;
                    oh8Var.o = false;
                    oh8Var.h = photoImage.z();
                    oh8Var.e = oh8Var.a.p();
                    oh8Var.d.getLocationInWindow(iArr);
                    oh8Var.j = 0;
                    if (PhotoViewer.P0(z77Var) && (pinnedHeader = euVar.getPinnedHeader()) != null) {
                        if (childAt instanceof uja) {
                            i2 = gl.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - oh8Var.c;
                        if (i5 > childAt.getHeight()) {
                            euVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return oh8Var;
                        }
                        int height = oh8Var.c - euVar.getHeight();
                        if (childAt instanceof uja) {
                            height -= gl.M(8.0f);
                        }
                        if (height >= 0) {
                            euVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return oh8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        zi4 zi4Var = this.a;
        if (!zi4Var.O) {
            zi4Var.h(zi4Var.F, zi4Var.G, zi4Var.I, zi4Var.H, zi4Var.E, zi4Var.K, zi4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return zi4.c((z77) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.P;
    }
}
