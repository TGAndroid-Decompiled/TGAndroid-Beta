package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class lk4 extends ul8 {
    public final zk4 a;

    public lk4(zk4 zk4Var) {
        this.a = zk4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return ki6.s(((db7) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        db7 db7Var2;
        mf0 mf0Var;
        if (db7Var != null) {
            cv cvVar = this.a.b;
            int childCount = cvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = cvVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof xsa) {
                    xsa xsaVar = (xsa) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= xsaVar.e) {
                            db7Var2 = null;
                        } else {
                            db7Var2 = xsaVar.b[i4];
                        }
                        if (db7Var2 == null) {
                            break;
                        }
                        if (db7Var2.f1() == db7Var.f1()) {
                            if (i4 >= xsaVar.e) {
                                mf0Var = null;
                            } else {
                                mf0Var = xsaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                            mf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof loa) {
                    loa loaVar = (loa) childAt;
                    if (loaVar.getMessage().f1() == db7Var.f1()) {
                        mf0 imageView = loaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof mz2) {
                        mz2 mz2Var = (mz2) childAt;
                        db7 db7Var3 = (db7) mz2Var.getParentObject();
                        if (db7Var3 != null && db7Var3.f1() == db7Var.f1()) {
                            photoImage = mz2Var.getPhotoImage();
                            mz2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    bm8 bm8Var = new bm8();
                    bm8Var.b = iArr[0];
                    bm8Var.c = iArr[1];
                    bm8Var.d = cvVar;
                    cvVar.getLocationInWindow(iArr);
                    bm8Var.n = -iArr[1];
                    bm8Var.a = photoImage;
                    bm8Var.o = false;
                    bm8Var.h = photoImage.z();
                    bm8Var.e = bm8Var.a.p();
                    bm8Var.d.getLocationInWindow(iArr);
                    bm8Var.j = 0;
                    if (PhotoViewer.P0(db7Var) && (pinnedHeader = cvVar.getPinnedHeader()) != null) {
                        if (childAt instanceof loa) {
                            i2 = bm.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - bm8Var.c;
                        if (i5 > childAt.getHeight()) {
                            cvVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return bm8Var;
                        }
                        int height = bm8Var.c - cvVar.getHeight();
                        if (childAt instanceof loa) {
                            height -= bm.M(8.0f);
                        }
                        if (height >= 0) {
                            cvVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return bm8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        zk4 zk4Var = this.a;
        if (!zk4Var.O) {
            zk4Var.h(zk4Var.F, zk4Var.G, zk4Var.I, zk4Var.H, zk4Var.E, zk4Var.K, zk4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return zk4.c((db7) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.P;
    }
}
