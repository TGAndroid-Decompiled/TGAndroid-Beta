package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class sj4 extends qj8 {
    public final gk4 a;

    public sj4(gk4 gk4Var) {
        this.a = gk4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return fg6.s(((k97) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        k97 k97Var2;
        gf0 gf0Var;
        if (k97Var != null) {
            xu xuVar = this.a.b;
            int childCount = xuVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = xuVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof tqa) {
                    tqa tqaVar = (tqa) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= tqaVar.e) {
                            k97Var2 = null;
                        } else {
                            k97Var2 = tqaVar.b[i4];
                        }
                        if (k97Var2 == null) {
                            break;
                        }
                        if (k97Var2.f1() == k97Var.f1()) {
                            if (i4 >= tqaVar.e) {
                                gf0Var = null;
                            } else {
                                gf0Var = tqaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = gf0Var.getImageReceiver();
                            gf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof hma) {
                    hma hmaVar = (hma) childAt;
                    if (hmaVar.getMessage().f1() == k97Var.f1()) {
                        gf0 imageView = hmaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof xy2) {
                        xy2 xy2Var = (xy2) childAt;
                        k97 k97Var3 = (k97) xy2Var.getParentObject();
                        if (k97Var3 != null && k97Var3.f1() == k97Var.f1()) {
                            photoImage = xy2Var.getPhotoImage();
                            xy2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    xj8 xj8Var = new xj8();
                    xj8Var.b = iArr[0];
                    xj8Var.c = iArr[1];
                    xj8Var.d = xuVar;
                    xuVar.getLocationInWindow(iArr);
                    xj8Var.n = -iArr[1];
                    xj8Var.a = photoImage;
                    xj8Var.o = false;
                    xj8Var.h = photoImage.z();
                    xj8Var.e = xj8Var.a.p();
                    xj8Var.d.getLocationInWindow(iArr);
                    xj8Var.j = 0;
                    if (PhotoViewer.P0(k97Var) && (pinnedHeader = xuVar.getPinnedHeader()) != null) {
                        if (childAt instanceof hma) {
                            i2 = ul.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - xj8Var.c;
                        if (i5 > childAt.getHeight()) {
                            xuVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return xj8Var;
                        }
                        int height = xj8Var.c - xuVar.getHeight();
                        if (childAt instanceof hma) {
                            height -= ul.M(8.0f);
                        }
                        if (height >= 0) {
                            xuVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return xj8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        gk4 gk4Var = this.a;
        if (!gk4Var.O) {
            gk4Var.h(gk4Var.F, gk4Var.G, gk4Var.I, gk4Var.H, gk4Var.E, gk4Var.K, gk4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return gk4.c((k97) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.P;
    }
}
