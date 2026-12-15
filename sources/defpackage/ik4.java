package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class ik4 extends ol8 {
    public final wk4 a;

    public ik4(wk4 wk4Var) {
        this.a = wk4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return fi6.s(((xa7) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        xa7 xa7Var2;
        mf0 mf0Var;
        if (xa7Var != null) {
            cv cvVar = this.a.b;
            int childCount = cvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = cvVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof rsa) {
                    rsa rsaVar = (rsa) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= rsaVar.e) {
                            xa7Var2 = null;
                        } else {
                            xa7Var2 = rsaVar.b[i4];
                        }
                        if (xa7Var2 == null) {
                            break;
                        }
                        if (xa7Var2.f1() == xa7Var.f1()) {
                            if (i4 >= rsaVar.e) {
                                mf0Var = null;
                            } else {
                                mf0Var = rsaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                            mf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof foa) {
                    foa foaVar = (foa) childAt;
                    if (foaVar.getMessage().f1() == xa7Var.f1()) {
                        mf0 imageView = foaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof mz2) {
                        mz2 mz2Var = (mz2) childAt;
                        xa7 xa7Var3 = (xa7) mz2Var.getParentObject();
                        if (xa7Var3 != null && xa7Var3.f1() == xa7Var.f1()) {
                            photoImage = mz2Var.getPhotoImage();
                            mz2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    vl8 vl8Var = new vl8();
                    vl8Var.b = iArr[0];
                    vl8Var.c = iArr[1];
                    vl8Var.d = cvVar;
                    cvVar.getLocationInWindow(iArr);
                    vl8Var.n = -iArr[1];
                    vl8Var.a = photoImage;
                    vl8Var.o = false;
                    vl8Var.h = photoImage.z();
                    vl8Var.e = vl8Var.a.p();
                    vl8Var.d.getLocationInWindow(iArr);
                    vl8Var.j = 0;
                    if (PhotoViewer.P0(xa7Var) && (pinnedHeader = cvVar.getPinnedHeader()) != null) {
                        if (childAt instanceof foa) {
                            i2 = bm.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - vl8Var.c;
                        if (i5 > childAt.getHeight()) {
                            cvVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return vl8Var;
                        }
                        int height = vl8Var.c - cvVar.getHeight();
                        if (childAt instanceof foa) {
                            height -= bm.M(8.0f);
                        }
                        if (height >= 0) {
                            cvVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return vl8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        wk4 wk4Var = this.a;
        if (!wk4Var.O) {
            wk4Var.h(wk4Var.F, wk4Var.G, wk4Var.I, wk4Var.H, wk4Var.E, wk4Var.K, wk4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return wk4.c((xa7) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.P;
    }
}
