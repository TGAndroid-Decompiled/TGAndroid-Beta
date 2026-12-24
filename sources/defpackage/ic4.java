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
public final class ic4 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        kc4 kc4Var;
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
        gu5 c;
        gu5 gu5Var;
        gu5 c2;
        int i;
        gu5 gu5Var2;
        mc4 mc4Var = (mc4) view;
        mc4Var.N = z;
        Bitmap bitmap = null;
        if (pmcVar instanceof kc4) {
            kc4Var = (kc4) pmcVar;
        } else {
            kc4Var = null;
        }
        mc4Var.setHost(kc4Var);
        mc4Var.setScrimHidden(false);
        mc4Var.setAlpha(1.0f);
        mc4Var.setCollapse(0.0f);
        tu7 tu7Var = (tu7) ykcVar.H;
        lc4 lc4Var = (lc4) ykcVar.I;
        ImageReceiver imageReceiver = mc4Var.b;
        if (mc4Var.J == tu7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        mc4Var.J = tu7Var;
        mc4Var.K = lc4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = tu7Var.b;
            ad0 ad0Var = new ad0((k0c) null);
            ad0Var.j(tu7Var.a, tu7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = uf4.y(photo2.sizes, bm.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize y = uf4.y(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                gu5 i2 = gu5.i(photoSize, tL_sponsoredMessage.photo);
                if (y != null && y != photoSize) {
                    gu5Var2 = gu5.i(y, tL_sponsoredMessage.photo);
                } else {
                    gu5Var2 = null;
                }
                z3 = true;
                imageReceiver.X(i2, "48_48", gu5Var2, "48_48_b", ad0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.e0(ad0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = mc4Var.c;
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
                photoSize2 = uf4.y(arrayList, bm.b1(false), false, null, false);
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
                mc4Var.L = f;
                BitmapDrawable i7 = fu5.i(arrayList);
                TLRPC.PhotoSize y2 = uf4.y(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = gu5.i(photoSize2, photo);
                } else {
                    c = gu5.c(photoSize2, document);
                }
                if (y2 != null && y2 != photoSize2) {
                    if (photo != null) {
                        c2 = gu5.i(y2, photo);
                    } else {
                        c2 = gu5.c(y2, document);
                    }
                    gu5Var = c2;
                } else {
                    gu5Var = null;
                }
                imageReceiver2.X(c, null, gu5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.e0(null);
                z4 = false;
            }
            mc4Var.M = z4;
            mc4Var.R = bitmap;
        }
        TextPaint textPaint = mc4Var.e;
        if (lc4Var.d) {
            typeface = bm.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        tu7Var.getClass();
        mc4Var.a0 = new CharSequence[0];
        mc4Var.setContentDescription(lc4Var.c + ", " + tu7Var.c + ", " + tu7Var.d);
        mc4Var.p();
        mc4Var.requestLayout();
        mc4Var.invalidate();
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.H == ykcVar2.H && Objects.equals(ykcVar.I, ykcVar2.I) && ykcVar.j == ykcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new mc4(context, k0cVar);
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.d == ykcVar2.d) {
            return true;
        }
        return false;
    }
}
