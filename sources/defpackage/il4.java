package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class il4 extends zm8 {
    public final vl4 a;

    public il4(vl4 vl4Var) {
        this.a = vl4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return fj6.s(((dc7) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        dc7 dc7Var2;
        cg0 cg0Var;
        if (dc7Var != null) {
            ov ovVar = this.a.b;
            int childCount = ovVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = ovVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof rsa) {
                    rsa rsaVar = (rsa) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= rsaVar.e) {
                            dc7Var2 = null;
                        } else {
                            dc7Var2 = rsaVar.b[i4];
                        }
                        if (dc7Var2 == null) {
                            break;
                        }
                        if (dc7Var2.j1() == dc7Var.j1()) {
                            if (i4 >= rsaVar.e) {
                                cg0Var = null;
                            } else {
                                cg0Var = rsaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                            cg0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof cpa) {
                    cpa cpaVar = (cpa) childAt;
                    if (cpaVar.getMessage().j1() == dc7Var.j1()) {
                        cg0 imageView = cpaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof sy2) {
                        sy2 sy2Var = (sy2) childAt;
                        dc7 dc7Var3 = (dc7) sy2Var.getParentObject();
                        if (dc7Var3 != null && dc7Var3.j1() == dc7Var.j1()) {
                            photoImage = sy2Var.getPhotoImage();
                            sy2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    gn8 gn8Var = new gn8();
                    gn8Var.b = iArr[0];
                    gn8Var.c = iArr[1];
                    gn8Var.d = ovVar;
                    ovVar.getLocationInWindow(iArr);
                    gn8Var.n = -iArr[1];
                    gn8Var.a = photoImage;
                    gn8Var.o = false;
                    gn8Var.h = photoImage.y();
                    gn8Var.e = gn8Var.a.o();
                    gn8Var.d.getLocationInWindow(iArr);
                    gn8Var.j = 0;
                    if (PhotoViewer.Q0(dc7Var) && (pinnedHeader = ovVar.getPinnedHeader()) != null) {
                        if (childAt instanceof cpa) {
                            i2 = nm.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - gn8Var.c;
                        if (i5 > childAt.getHeight()) {
                            ovVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return gn8Var;
                        }
                        int height = gn8Var.c - ovVar.getHeight();
                        if (childAt instanceof cpa) {
                            height -= nm.M(8.0f);
                        }
                        if (height >= 0) {
                            ovVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return gn8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        vl4 vl4Var = this.a;
        if (!vl4Var.R) {
            vl4Var.h(vl4Var.I, vl4Var.J, vl4Var.L, vl4Var.K, vl4Var.H, vl4Var.N, vl4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return vl4.c((dc7) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.S;
    }
}
