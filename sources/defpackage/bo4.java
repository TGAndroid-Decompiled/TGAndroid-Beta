package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class bo4 extends js8 {
    public final po4 a;

    public bo4(po4 po4Var) {
        this.a = po4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return on6.s(((ug7) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        ug7 ug7Var2;
        xf0 xf0Var;
        if (ug7Var != null) {
            ev evVar = this.a.b;
            int childCount = evVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = evVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof q0b) {
                    q0b q0bVar = (q0b) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= q0bVar.e) {
                            ug7Var2 = null;
                        } else {
                            ug7Var2 = q0bVar.b[i4];
                        }
                        if (ug7Var2 == null) {
                            break;
                        }
                        if (ug7Var2.f1() == ug7Var.f1()) {
                            if (i4 >= q0bVar.e) {
                                xf0Var = null;
                            } else {
                                xf0Var = q0bVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = xf0Var.getImageReceiver();
                            xf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof jwa) {
                    jwa jwaVar = (jwa) childAt;
                    if (jwaVar.getMessage().f1() == ug7Var.f1()) {
                        xf0 imageView = jwaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof r03) {
                        r03 r03Var = (r03) childAt;
                        ug7 ug7Var3 = (ug7) r03Var.getParentObject();
                        if (ug7Var3 != null && ug7Var3.f1() == ug7Var.f1()) {
                            photoImage = r03Var.getPhotoImage();
                            r03Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    qs8 qs8Var = new qs8();
                    qs8Var.b = iArr[0];
                    qs8Var.c = iArr[1];
                    qs8Var.d = evVar;
                    evVar.getLocationInWindow(iArr);
                    qs8Var.n = -iArr[1];
                    qs8Var.a = photoImage;
                    qs8Var.o = false;
                    qs8Var.h = photoImage.y();
                    qs8Var.e = qs8Var.a.o();
                    qs8Var.d.getLocationInWindow(iArr);
                    qs8Var.j = 0;
                    if (PhotoViewer.P0(ug7Var) && (pinnedHeader = evVar.getPinnedHeader()) != null) {
                        if (childAt instanceof jwa) {
                            i2 = cm.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - qs8Var.c;
                        if (i5 > childAt.getHeight()) {
                            evVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return qs8Var;
                        }
                        int height = qs8Var.c - evVar.getHeight();
                        if (childAt instanceof jwa) {
                            height -= cm.M(8.0f);
                        }
                        if (height >= 0) {
                            evVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return qs8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        po4 po4Var = this.a;
        if (!po4Var.R) {
            po4Var.h(po4Var.I, po4Var.J, po4Var.L, po4Var.K, po4Var.H, po4Var.N, po4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return po4.c((ug7) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.S;
    }
}
