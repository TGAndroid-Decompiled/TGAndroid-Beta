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
        return qf6.s(((u87) this.a.f.get(i)).k.date, false);
    }

    @Override
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        int i2;
        u87 u87Var2;
        bf0 bf0Var;
        if (u87Var != null) {
            su suVar = this.a.b;
            int childCount = suVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = suVar.getChildAt(i3);
                int[] iArr = new int[2];
                if (childAt instanceof zoa) {
                    zoa zoaVar = (zoa) childAt;
                    photoImage = null;
                    for (int i4 = 0; i4 < 6; i4++) {
                        if (i4 >= zoaVar.e) {
                            u87Var2 = null;
                        } else {
                            u87Var2 = zoaVar.b[i4];
                        }
                        if (u87Var2 == null) {
                            break;
                        }
                        if (u87Var2.f1() == u87Var.f1()) {
                            if (i4 >= zoaVar.e) {
                                bf0Var = null;
                            } else {
                                bf0Var = zoaVar.a[i4].a;
                            }
                            ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                            bf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                    }
                } else if (childAt instanceof oka) {
                    oka okaVar = (oka) childAt;
                    if (okaVar.getMessage().f1() == u87Var.f1()) {
                        bf0 imageView = okaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof ty2) {
                        ty2 ty2Var = (ty2) childAt;
                        u87 u87Var3 = (u87) ty2Var.getParentObject();
                        if (u87Var3 != null && u87Var3.f1() == u87Var.f1()) {
                            photoImage = ty2Var.getPhotoImage();
                            ty2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    ii8 ii8Var = new ii8();
                    ii8Var.b = iArr[0];
                    ii8Var.c = iArr[1];
                    ii8Var.d = suVar;
                    suVar.getLocationInWindow(iArr);
                    ii8Var.n = -iArr[1];
                    ii8Var.a = photoImage;
                    ii8Var.o = false;
                    ii8Var.h = photoImage.z();
                    ii8Var.e = ii8Var.a.p();
                    ii8Var.d.getLocationInWindow(iArr);
                    ii8Var.j = 0;
                    if (PhotoViewer.P0(u87Var) && (pinnedHeader = suVar.getPinnedHeader()) != null) {
                        if (childAt instanceof oka) {
                            i2 = pl.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        int i5 = i2 - ii8Var.c;
                        if (i5 > childAt.getHeight()) {
                            suVar.scrollBy(0, -(pinnedHeader.getHeight() + i5));
                            return ii8Var;
                        }
                        int height = ii8Var.c - suVar.getHeight();
                        if (childAt instanceof oka) {
                            height -= pl.M(8.0f);
                        }
                        if (height >= 0) {
                            suVar.scrollBy(0, childAt.getHeight() + height);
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
        return uj4.c((u87) this.a.f.get(i), true, 0, null);
    }

    @Override
    public final int x() {
        return this.a.P;
    }
}
