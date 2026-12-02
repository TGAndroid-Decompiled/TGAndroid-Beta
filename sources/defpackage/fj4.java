package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class fj4 extends bi8 {
    public final uj4 a;

    public fj4(uj4 uj4Var) {
        this.a = uj4Var;
    }

    @Override
    public final CharSequence B(int i) {
        return pf6.s(((t87) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        t87 t87Var2;
        af0 af0Var;
        if (t87Var != null) {
            ru ruVar = this.a.b;
            int childCount = ruVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = ruVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof zoa) {
                    zoa zoaVar = (zoa) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= zoaVar.e) {
                            t87Var2 = null;
                        } else {
                            t87Var2 = zoaVar.b[i4];
                        }
                        if (t87Var2 == null) {
                            break;
                        }
                        if (t87Var2.e1() == t87Var.e1()) {
                            if (i4 >= zoaVar.e) {
                                af0Var = null;
                            } else {
                                af0Var = zoaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = af0Var.getImageReceiver();
                            af0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof oka) {
                    oka okaVar = (oka) childAt;
                    if (okaVar.getMessage().e1() == t87Var.e1()) {
                        af0 imageView = okaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof sy2) {
                        sy2 sy2Var = (sy2) childAt;
                        t87 t87Var3 = (t87) sy2Var.getParentObject();
                        if (t87Var3 != null && t87Var3.e1() == t87Var.e1()) {
                            photoImage = sy2Var.getPhotoImage();
                            sy2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    ii8 ii8Var = new ii8();
                    ii8Var.b = iArr[0];
                    ii8Var.c = iArr[1];
                    ii8Var.d = ruVar;
                    ruVar.getLocationInWindow(iArr);
                    ii8Var.n = -iArr[1];
                    ii8Var.a = photoImage;
                    ii8Var.o = false;
                    ii8Var.h = photoImage.z();
                    ii8Var.e = ii8Var.a.p();
                    ii8Var.d.getLocationInWindow(iArr);
                    ii8Var.j = 0;
                    if (PhotoViewer.P0(t87Var) && (pinnedHeader = ruVar.getPinnedHeader()) != null) {
                        if (childAt instanceof oka) {
                            i2 = ol.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - ii8Var.c;
                        if (i5 > childAt.getHeight()) {
                            ruVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return ii8Var;
                        }
                        int height = ii8Var.c - ruVar.getHeight();
                        if (childAt instanceof oka) {
                            height -= ol.M(8.0f);
                        }
                        if (height >= 0) {
                            ruVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return ii8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean a0() {
        uj4 uj4Var = this.a;
        if (!uj4Var.O) {
            uj4Var.h(uj4Var.F, uj4Var.G, uj4Var.I, uj4Var.H, uj4Var.E, uj4Var.K, uj4Var.x, false);
            return true;
        }
        return true;
    }

    @Override
    public final CharSequence d0(int i) {
        return uj4.c((t87) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.P;
    }
}
