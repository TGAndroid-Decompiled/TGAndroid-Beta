package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class li4 extends kh8 {
    public final aj4 a;

    public li4(aj4 aj4Var) {
        this.a = aj4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return ve6.s(((a87) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        a87 a87Var2;
        ne0 ne0Var;
        if (a87Var != null) {
            eu euVar = this.a.b;
            int childCount = euVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = euVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof joa) {
                    joa joaVar = (joa) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= joaVar.e) {
                            a87Var2 = null;
                        } else {
                            a87Var2 = joaVar.b[i4];
                        }
                        if (a87Var2 == null) {
                            break;
                        }
                        if (a87Var2.e1() == a87Var.e1()) {
                            if (i4 >= joaVar.e) {
                                ne0Var = null;
                            } else {
                                ne0Var = joaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                            ne0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof xja) {
                    xja xjaVar = (xja) childAt;
                    if (xjaVar.getMessage().e1() == a87Var.e1()) {
                        ne0 imageView = xjaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof zx2) {
                        zx2 zx2Var = (zx2) childAt;
                        a87 a87Var3 = (a87) zx2Var.getParentObject();
                        if (a87Var3 != null && a87Var3.e1() == a87Var.e1()) {
                            photoImage = zx2Var.getPhotoImage();
                            zx2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    rh8 rh8Var = new rh8();
                    rh8Var.b = iArr[0];
                    rh8Var.c = iArr[1];
                    rh8Var.d = euVar;
                    euVar.getLocationInWindow(iArr);
                    rh8Var.n = -iArr[1];
                    rh8Var.a = photoImage;
                    rh8Var.o = false;
                    rh8Var.h = photoImage.z();
                    rh8Var.e = rh8Var.a.p();
                    rh8Var.d.getLocationInWindow(iArr);
                    rh8Var.j = 0;
                    if (PhotoViewer.P0(a87Var) && (pinnedHeader = euVar.getPinnedHeader()) != null) {
                        if (childAt instanceof xja) {
                            i2 = gl.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - rh8Var.c;
                        if (i5 > childAt.getHeight()) {
                            euVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return rh8Var;
                        }
                        int height = rh8Var.c - euVar.getHeight();
                        if (childAt instanceof xja) {
                            height -= gl.M(8.0f);
                        }
                        if (height >= 0) {
                            euVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return rh8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        aj4 aj4Var = this.a;
        if (!aj4Var.O) {
            aj4Var.h(aj4Var.F, aj4Var.G, aj4Var.I, aj4Var.H, aj4Var.E, aj4Var.K, aj4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return aj4.c((a87) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.P;
    }
}
