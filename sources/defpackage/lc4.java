package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextPaint;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class lc4 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        nc4 nc4Var;
        boolean z2;
        Typeface typeface;
        TLRPC.PhotoSize photoSize;
        boolean z3;
        TLRPC.Document document;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.PhotoSize photoSize2;
        boolean z4;
        float f;
        vt5 c;
        vt5 vt5Var;
        vt5 c2;
        int i;
        vt5 vt5Var2;
        pc4 pc4Var = (pc4) view;
        pc4Var.N = z;
        Bitmap bitmap = null;
        if (akcVar instanceof nc4) {
            nc4Var = (nc4) akcVar;
        } else {
            nc4Var = null;
        }
        pc4Var.setHost(nc4Var);
        pc4Var.setScrimHidden(false);
        pc4Var.setAlpha(1.0f);
        pc4Var.setCollapse(0.0f);
        qt7 qt7Var = (qt7) kicVar.H;
        oc4 oc4Var = (oc4) kicVar.I;
        ImageReceiver imageReceiver = pc4Var.b;
        if (pc4Var.J == qt7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        pc4Var.J = qt7Var;
        pc4Var.K = oc4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = qt7Var.b;
            ad0 ad0Var = new ad0((cyb) null);
            ad0Var.j(qt7Var.a, qt7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = xf4.x(photo2.sizes, bm.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize x = xf4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                vt5 i2 = vt5.i(photoSize, tL_sponsoredMessage.photo);
                if (x != null && x != photoSize) {
                    vt5Var2 = vt5.i(x, tL_sponsoredMessage.photo);
                } else {
                    vt5Var2 = null;
                }
                z3 = true;
                imageReceiver.Z(i2, "48_48", vt5Var2, "48_48_b", ad0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.g0(ad0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = pc4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            if (photo != null) {
                arrayList = photo.sizes;
            } else if (document != null) {
                arrayList = document.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize2 = xf4.x(arrayList, bm.a1(false), false, null, false);
            } else {
                photoSize2 = null;
            }
            if (photoSize2 != null && !(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                int i3 = photoSize2.w;
                int i4 = photoSize2.h;
                if (document != null) {
                    ArrayList<TLRPC.DocumentAttribute> arrayList2 = document.attributes;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        TLRPC.DocumentAttribute documentAttribute = arrayList2.get(i5);
                        i5++;
                        TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                        if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize)) {
                            int i6 = documentAttribute2.w;
                            if (i6 > 0 && (i = documentAttribute2.h) > 0) {
                                i4 = i;
                                i3 = i6;
                            }
                        }
                    }
                }
                if (i3 > 0 && i4 > 0) {
                    f = i3 / i4;
                } else {
                    f = 1.5f;
                }
                pc4Var.L = f;
                BitmapDrawable i7 = ut5.i(arrayList);
                TLRPC.PhotoSize x2 = xf4.x(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = vt5.i(photoSize2, photo);
                } else {
                    c = vt5.c(photoSize2, document);
                }
                if (x2 != null && x2 != photoSize2) {
                    if (photo != null) {
                        c2 = vt5.i(x2, photo);
                    } else {
                        c2 = vt5.c(x2, document);
                    }
                    vt5Var = c2;
                } else {
                    vt5Var = null;
                }
                imageReceiver2.Z(c, null, vt5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.g0(null);
                z4 = false;
            }
            pc4Var.M = z4;
            pc4Var.R = bitmap;
        }
        TextPaint textPaint = pc4Var.e;
        if (oc4Var.d) {
            typeface = bm.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        qt7Var.getClass();
        pc4Var.a0 = new CharSequence[0];
        pc4Var.setContentDescription(oc4Var.c + ", " + qt7Var.c + ", " + qt7Var.d);
        pc4Var.p();
        pc4Var.requestLayout();
        pc4Var.invalidate();
    }

    @Override
    public final boolean c(kic kicVar, kic kicVar2) {
        if (kicVar.H == kicVar2.H && Objects.equals(kicVar.I, kicVar2.I) && kicVar.j == kicVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new pc4(context, cybVar);
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.d == kicVar2.d) {
            return true;
        }
        return false;
    }
}
