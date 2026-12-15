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
public final class ic4 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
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
        qt5 c;
        qt5 qt5Var;
        qt5 c2;
        int i;
        qt5 qt5Var2;
        mc4 mc4Var = (mc4) view;
        mc4Var.N = z;
        Bitmap bitmap = null;
        if (pjcVar instanceof kc4) {
            kc4Var = (kc4) pjcVar;
        } else {
            kc4Var = null;
        }
        mc4Var.setHost(kc4Var);
        mc4Var.setScrimHidden(false);
        mc4Var.setAlpha(1.0f);
        mc4Var.setCollapse(0.0f);
        kt7 kt7Var = (kt7) zhcVar.H;
        lc4 lc4Var = (lc4) zhcVar.I;
        ImageReceiver imageReceiver = mc4Var.b;
        if (mc4Var.J == kt7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        mc4Var.J = kt7Var;
        mc4Var.K = lc4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = kt7Var.b;
            ad0 ad0Var = new ad0((rxb) null);
            ad0Var.j(kt7Var.a, kt7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = uf4.x(photo2.sizes, bm.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize x = uf4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                qt5 i2 = qt5.i(photoSize, tL_sponsoredMessage.photo);
                if (x != null && x != photoSize) {
                    qt5Var2 = qt5.i(x, tL_sponsoredMessage.photo);
                } else {
                    qt5Var2 = null;
                }
                z3 = true;
                imageReceiver.Z(i2, "48_48", qt5Var2, "48_48_b", ad0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.g0(ad0Var);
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
                photoSize2 = uf4.x(arrayList, bm.a1(false), false, null, false);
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
                BitmapDrawable i7 = pt5.i(arrayList);
                TLRPC.PhotoSize x2 = uf4.x(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = qt5.i(photoSize2, photo);
                } else {
                    c = qt5.c(photoSize2, document);
                }
                if (x2 != null && x2 != photoSize2) {
                    if (photo != null) {
                        c2 = qt5.i(x2, photo);
                    } else {
                        c2 = qt5.c(x2, document);
                    }
                    qt5Var = c2;
                } else {
                    qt5Var = null;
                }
                imageReceiver2.Z(c, null, qt5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.g0(null);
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
        kt7Var.getClass();
        mc4Var.a0 = new CharSequence[0];
        mc4Var.setContentDescription(lc4Var.c + ", " + kt7Var.c + ", " + kt7Var.d);
        mc4Var.p();
        mc4Var.requestLayout();
        mc4Var.invalidate();
    }

    @Override
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.H == zhcVar2.H && Objects.equals(zhcVar.I, zhcVar2.I) && zhcVar.j == zhcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new mc4(context, rxbVar);
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.d == zhcVar2.d) {
            return true;
        }
        return false;
    }
}
