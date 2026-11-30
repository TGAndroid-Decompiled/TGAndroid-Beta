package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class hh4 extends ye8 {
    public final vh4 a;

    public hh4(vh4 vh4Var) {
        this.a = vh4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return sc6.s(((y57) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        y57 y57Var2;
        de0 de0Var;
        if (y57Var != null) {
            fu fuVar = this.a.b;
            int childCount = fuVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = fuVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof wla) {
                    wla wlaVar = (wla) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= wlaVar.e) {
                            y57Var2 = null;
                        } else {
                            y57Var2 = wlaVar.b[i4];
                        }
                        if (y57Var2 == null) {
                            break;
                        }
                        if (y57Var2.e1() == y57Var.e1()) {
                            if (i4 >= wlaVar.e) {
                                de0Var = null;
                            } else {
                                de0Var = wlaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = de0Var.getImageReceiver();
                            de0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof mha) {
                    mha mhaVar = (mha) childAt;
                    if (mhaVar.getMessage().e1() == y57Var.e1()) {
                        de0 imageView = mhaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof ex2) {
                        ex2 ex2Var = (ex2) childAt;
                        y57 y57Var3 = (y57) ex2Var.getParentObject();
                        if (y57Var3 != null && y57Var3.e1() == y57Var.e1()) {
                            photoImage = ex2Var.getPhotoImage();
                            ex2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    ff8 ff8Var = new ff8();
                    ff8Var.b = iArr[0];
                    ff8Var.c = iArr[1];
                    ff8Var.d = fuVar;
                    fuVar.getLocationInWindow(iArr);
                    ff8Var.n = -iArr[1];
                    ff8Var.a = photoImage;
                    ff8Var.o = false;
                    ff8Var.h = photoImage.z();
                    ff8Var.e = ff8Var.a.p();
                    ff8Var.d.getLocationInWindow(iArr);
                    ff8Var.j = 0;
                    if (PhotoViewer.P0(y57Var) && (pinnedHeader = fuVar.getPinnedHeader()) != null) {
                        if (childAt instanceof mha) {
                            i2 = gl.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - ff8Var.c;
                        if (i5 > childAt.getHeight()) {
                            fuVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return ff8Var;
                        }
                        int height = ff8Var.c - fuVar.getHeight();
                        if (childAt instanceof mha) {
                            height -= gl.M(8.0f);
                        }
                        if (height >= 0) {
                            fuVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return ff8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        vh4 vh4Var = this.a;
        if (!vh4Var.O) {
            vh4Var.h(vh4Var.F, vh4Var.G, vh4Var.I, vh4Var.H, vh4Var.E, vh4Var.K, vh4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return vh4.c((y57) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.P;
    }
}
