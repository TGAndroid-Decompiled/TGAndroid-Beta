package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class kk4 extends rl8 {
    public final yk4 a;

    public kk4(yk4 yk4Var) {
        this.a = yk4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return hi6.s(((ab7) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        ab7 ab7Var2;
        mf0 mf0Var;
        if (ab7Var != null) {
            cv cvVar = this.a.b;
            int childCount = cvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = cvVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof usa) {
                    usa usaVar = (usa) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= usaVar.e) {
                            ab7Var2 = null;
                        } else {
                            ab7Var2 = usaVar.b[i4];
                        }
                        if (ab7Var2 == null) {
                            break;
                        }
                        if (ab7Var2.f1() == ab7Var.f1()) {
                            if (i4 >= usaVar.e) {
                                mf0Var = null;
                            } else {
                                mf0Var = usaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                            mf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof ioa) {
                    ioa ioaVar = (ioa) childAt;
                    if (ioaVar.getMessage().f1() == ab7Var.f1()) {
                        mf0 imageView = ioaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof mz2) {
                        mz2 mz2Var = (mz2) childAt;
                        ab7 ab7Var3 = (ab7) mz2Var.getParentObject();
                        if (ab7Var3 != null && ab7Var3.f1() == ab7Var.f1()) {
                            photoImage = mz2Var.getPhotoImage();
                            mz2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    yl8 yl8Var = new yl8();
                    yl8Var.b = iArr[0];
                    yl8Var.c = iArr[1];
                    yl8Var.d = cvVar;
                    cvVar.getLocationInWindow(iArr);
                    yl8Var.n = -iArr[1];
                    yl8Var.a = photoImage;
                    yl8Var.o = false;
                    yl8Var.h = photoImage.z();
                    yl8Var.e = yl8Var.a.p();
                    yl8Var.d.getLocationInWindow(iArr);
                    yl8Var.j = 0;
                    if (PhotoViewer.P0(ab7Var) && (pinnedHeader = cvVar.getPinnedHeader()) != null) {
                        if (childAt instanceof ioa) {
                            i2 = bm.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - yl8Var.c;
                        if (i5 > childAt.getHeight()) {
                            cvVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return yl8Var;
                        }
                        int height = yl8Var.c - cvVar.getHeight();
                        if (childAt instanceof ioa) {
                            height -= bm.M(8.0f);
                        }
                        if (height >= 0) {
                            cvVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return yl8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        yk4 yk4Var = this.a;
        if (!yk4Var.O) {
            yk4Var.h(yk4Var.F, yk4Var.G, yk4Var.I, yk4Var.H, yk4Var.E, yk4Var.K, yk4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return yk4.c((ab7) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.P;
    }
}
