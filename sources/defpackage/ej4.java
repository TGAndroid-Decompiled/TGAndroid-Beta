package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class ej4 extends ai8 {
    public final tj4 a;

    public ej4(tj4 tj4Var) {
        this.a = tj4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return of6.s(((s87) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        s87 s87Var2;
        af0 af0Var;
        if (s87Var != null) {
            ru ruVar = this.a.b;
            int childCount = ruVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = ruVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof yoa) {
                    yoa yoaVar = (yoa) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= yoaVar.e) {
                            s87Var2 = null;
                        } else {
                            s87Var2 = yoaVar.b[i4];
                        }
                        if (s87Var2 == null) {
                            break;
                        }
                        if (s87Var2.e1() == s87Var.e1()) {
                            if (i4 >= yoaVar.e) {
                                af0Var = null;
                            } else {
                                af0Var = yoaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = af0Var.getImageReceiver();
                            af0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof nka) {
                    nka nkaVar = (nka) childAt;
                    if (nkaVar.getMessage().e1() == s87Var.e1()) {
                        af0 imageView = nkaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof sy2) {
                        sy2 sy2Var = (sy2) childAt;
                        s87 s87Var3 = (s87) sy2Var.getParentObject();
                        if (s87Var3 != null && s87Var3.e1() == s87Var.e1()) {
                            photoImage = sy2Var.getPhotoImage();
                            sy2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    hi8 hi8Var = new hi8();
                    hi8Var.b = iArr[0];
                    hi8Var.c = iArr[1];
                    hi8Var.d = ruVar;
                    ruVar.getLocationInWindow(iArr);
                    hi8Var.n = -iArr[1];
                    hi8Var.a = photoImage;
                    hi8Var.o = false;
                    hi8Var.h = photoImage.z();
                    hi8Var.e = hi8Var.a.p();
                    hi8Var.d.getLocationInWindow(iArr);
                    hi8Var.j = 0;
                    if (PhotoViewer.P0(s87Var) && (pinnedHeader = ruVar.getPinnedHeader()) != null) {
                        if (childAt instanceof nka) {
                            i2 = ol.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - hi8Var.c;
                        if (i5 > childAt.getHeight()) {
                            ruVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return hi8Var;
                        }
                        int height = hi8Var.c - ruVar.getHeight();
                        if (childAt instanceof nka) {
                            height -= ol.M(8.0f);
                        }
                        if (height >= 0) {
                            ruVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return hi8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        tj4 tj4Var = this.a;
        if (!tj4Var.O) {
            tj4Var.h(tj4Var.F, tj4Var.G, tj4Var.I, tj4Var.H, tj4Var.E, tj4Var.K, tj4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return tj4.c((s87) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.P;
    }
}
