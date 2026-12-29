package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class ft9 {
    public static ColorMatrixColorFilter f;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public Bitmap c;
    public final RadialProgress2 d;
    public c87 e;

    public ft9(ct9 ct9Var, ule uleVar) {
        this.a = new ImageReceiver(ct9Var);
        this.b = new ImageReceiver(ct9Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(ct9Var, uleVar);
        this.d = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        radialProgress2.setIcon(3, false, false);
    }

    public final void a() {
        String str;
        String sb;
        TLRPC.Photo photo;
        TLRPC.Document document;
        TLRPC.PhotoSize photoSize;
        int abs;
        c87 c87Var = this.e;
        TLRPC.PhotoSize photoSize2 = null;
        ImageReceiver imageReceiver = this.a;
        if (c87Var == null) {
            imageReceiver.e0(null);
            return;
        }
        int i = nm.q.x;
        String o = sh4.o(i, i, "_");
        StringBuilder sb2 = new StringBuilder();
        c87 c87Var2 = this.e;
        if (c87Var2 == null) {
            sb = "null";
        } else {
            if (c87Var2.b) {
                str = "v";
            } else if (c87Var2.c) {
                str = "a";
            } else {
                str = "p";
            }
            if (c87Var2.e != null) {
                StringBuilder l = h50.l(str, ":local:");
                l.append(this.e.e);
                sb = l.toString();
            } else {
                long j = 0;
                if (c87Var2.b()) {
                    c87 c87Var3 = this.e;
                    TLRPC.Document document2 = c87Var3.h;
                    if (document2 != null) {
                        j = document2.id;
                    } else {
                        TLRPC.Photo photo2 = c87Var3.g;
                        if (photo2 != null) {
                            j = photo2.id;
                        }
                    }
                }
                StringBuilder l2 = h50.l(str, ":");
                l2.append((int) this.e.a);
                l2.append(":");
                l2.append(j);
                sb = l2.toString();
            }
        }
        sb2.append(sb);
        sb2.append("@");
        sb2.append(o);
        if (sb2.toString().equals(null)) {
            return;
        }
        this.e.getClass();
        c87 c87Var4 = this.e;
        boolean z = c87Var4.b;
        String str2 = c87Var4.e;
        if (z) {
            if (str2 != null) {
                imageReceiver.m0(0, 0, false);
                imageReceiver.W(au5.o(this.e.e), "g", null, o, null, o, null, 0L, null, null, 0);
            } else if (c87Var4.b() && (document = this.e.h) != null) {
                ArrayList<TLRPC.PhotoSize> arrayList = document.thumbs;
                int b1 = nm.b1(false);
                if (arrayList == null) {
                    photoSize = null;
                } else {
                    int i2 = Integer.MAX_VALUE;
                    photoSize = null;
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        TLRPC.PhotoSize photoSize3 = arrayList.get(i3);
                        if (!(photoSize3 instanceof TLRPC.TL_photoStrippedSize) && !(photoSize3 instanceof TLRPC.TL_photoPathSize) && (abs = Math.abs(Math.max(photoSize3.w, photoSize3.h) - b1)) < i2) {
                            photoSize = photoSize3;
                            i2 = abs;
                        }
                    }
                }
                ArrayList<TLRPC.PhotoSize> arrayList2 = this.e.h.thumbs;
                if (arrayList2 != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            break;
                        } else if (arrayList2.get(i4) instanceof TLRPC.TL_photoStrippedSize) {
                            photoSize2 = arrayList2.get(i4);
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
                imageReceiver.m0(0, 0, false);
                imageReceiver.W(au5.b(this.e.h), "g", au5.c(photoSize, this.e.h), o, au5.c(photoSize2, this.e.h), o, null, 0L, null, this.e.h, 0);
            } else {
                imageReceiver.e0(null);
            }
        } else if (str2 != null) {
            imageReceiver.m0(c87Var4.l, c87Var4.m, true);
            imageReceiver.b0(au5.g(this.e.e), o, null, null, null, 0);
        } else if (c87Var4.b() && (photo = this.e.g) != null) {
            TLRPC.PhotoSize y = pg4.y(photo.sizes, nm.b1(false), false, null, false);
            TLRPC.PhotoSize y2 = pg4.y(this.e.g.sizes, 100, false, null, false);
            imageReceiver.m0(0, 0, false);
            imageReceiver.X(au5.i(y, this.e.g), o, au5.i(y2, this.e.g), o, null, 0L, null, this.e.g, 0);
        } else {
            imageReceiver.e0(null);
        }
    }

    public final boolean b() {
        ImageReceiver imageReceiver;
        Bitmap m;
        if (c() && (m = (imageReceiver = this.a).m()) != null && !m.isRecycled()) {
            ImageReceiver imageReceiver2 = this.b;
            if ((imageReceiver2.m() == null || imageReceiver.l() == null) && (m != this.c || imageReceiver2.m() == null)) {
                this.c = m;
                imageReceiver2.d0(Utilities.E(m, false));
                ColorMatrixColorFilter colorMatrixColorFilter = f;
                if (colorMatrixColorFilter == null) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    nm.p2(colorMatrix, 0.9f);
                    nm.i(colorMatrix, 0.6f);
                    ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                    f = colorMatrixColorFilter2;
                    colorMatrixColorFilter = colorMatrixColorFilter2;
                }
                imageReceiver2.r1 = colorMatrixColorFilter;
            }
            if (imageReceiver2.m() != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean c() {
        c87 c87Var = this.e;
        if (c87Var != null) {
            if (c87Var.e != null || c87Var.b()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean d() {
        c87 c87Var = this.e;
        if (c87Var != null && !c87Var.b && !c87Var.b()) {
            int i = this.e.l;
            if (i == 90 || i == 270) {
                return true;
            }
            return false;
        }
        return false;
    }
}
