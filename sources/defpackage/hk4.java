package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class hk4 extends kn8 {
    public final vk4 a;

    public hk4(vk4 vk4Var) {
        this.a = vk4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return wi6.s(((fc7) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        fc7 fc7Var2;
        mf0 mf0Var;
        if (fc7Var != null) {
            cv cvVar = this.a.b;
            int childCount = cvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = cvVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof oua) {
                    oua ouaVar = (oua) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= ouaVar.e) {
                            fc7Var2 = null;
                        } else {
                            fc7Var2 = ouaVar.b[i4];
                        }
                        if (fc7Var2 == null) {
                            break;
                        }
                        if (fc7Var2.i1() == fc7Var.i1()) {
                            if (i4 >= ouaVar.e) {
                                mf0Var = null;
                            } else {
                                mf0Var = ouaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                            mf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof jqa) {
                    jqa jqaVar = (jqa) childAt;
                    if (jqaVar.getMessage().i1() == fc7Var.i1()) {
                        mf0 imageView = jqaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof jz2) {
                        jz2 jz2Var = (jz2) childAt;
                        fc7 fc7Var3 = (fc7) jz2Var.getParentObject();
                        if (fc7Var3 != null && fc7Var3.i1() == fc7Var.i1()) {
                            photoImage = jz2Var.getPhotoImage();
                            jz2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    rn8 rn8Var = new rn8();
                    rn8Var.b = iArr[0];
                    rn8Var.c = iArr[1];
                    rn8Var.d = cvVar;
                    cvVar.getLocationInWindow(iArr);
                    rn8Var.n = -iArr[1];
                    rn8Var.a = photoImage;
                    rn8Var.o = false;
                    rn8Var.h = photoImage.y();
                    rn8Var.e = rn8Var.a.o();
                    rn8Var.d.getLocationInWindow(iArr);
                    rn8Var.j = 0;
                    if (PhotoViewer.Q0(fc7Var) && (pinnedHeader = cvVar.getPinnedHeader()) != null) {
                        if (childAt instanceof jqa) {
                            i2 = bm.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - rn8Var.c;
                        if (i5 > childAt.getHeight()) {
                            cvVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return rn8Var;
                        }
                        int height = rn8Var.c - cvVar.getHeight();
                        if (childAt instanceof jqa) {
                            height -= bm.M(8.0f);
                        }
                        if (height >= 0) {
                            cvVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return rn8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        vk4 vk4Var = this.a;
        if (!vk4Var.O) {
            vk4Var.h(vk4Var.F, vk4Var.G, vk4Var.I, vk4Var.H, vk4Var.E, vk4Var.K, vk4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return vk4.c((fc7) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.P;
    }
}
