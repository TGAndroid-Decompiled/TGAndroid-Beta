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
public final class ta4 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        va4 va4Var;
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
        iq5 c;
        iq5 iq5Var;
        iq5 c2;
        int i;
        iq5 iq5Var2;
        xa4 xa4Var = (xa4) view;
        xa4Var.N = z;
        Bitmap bitmap = null;
        if (qecVar instanceof va4) {
            va4Var = (va4) qecVar;
        } else {
            va4Var = null;
        }
        xa4Var.setHost(va4Var);
        xa4Var.setScrimHidden(false);
        xa4Var.setAlpha(1.0f);
        xa4Var.setCollapse(0.0f);
        eq7 eq7Var = (eq7) cdcVar.H;
        wa4 wa4Var = (wa4) cdcVar.I;
        ImageReceiver imageReceiver = xa4Var.b;
        if (xa4Var.J == eq7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        xa4Var.J = eq7Var;
        xa4Var.K = wa4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = eq7Var.b;
            bc0 bc0Var = new bc0((vsb) null);
            bc0Var.j(eq7Var.a, eq7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = ud4.x(photo2.sizes, gl.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize x = ud4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                iq5 i2 = iq5.i(photoSize, tL_sponsoredMessage.photo);
                if (x != null && x != photoSize) {
                    iq5Var2 = iq5.i(x, tL_sponsoredMessage.photo);
                } else {
                    iq5Var2 = null;
                }
                z3 = true;
                imageReceiver.Z(i2, "48_48", iq5Var2, "48_48_b", bc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.g0(bc0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = xa4Var.c;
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
                photoSize2 = ud4.x(arrayList, gl.Z0(false), false, null, false);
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
                xa4Var.L = f;
                BitmapDrawable i7 = hq5.i(arrayList);
                TLRPC.PhotoSize x2 = ud4.x(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = iq5.i(photoSize2, photo);
                } else {
                    c = iq5.c(photoSize2, document);
                }
                if (x2 != null && x2 != photoSize2) {
                    if (photo != null) {
                        c2 = iq5.i(x2, photo);
                    } else {
                        c2 = iq5.c(x2, document);
                    }
                    iq5Var = c2;
                } else {
                    iq5Var = null;
                }
                imageReceiver2.Z(c, null, iq5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.g0(null);
                z4 = false;
            }
            xa4Var.M = z4;
            xa4Var.R = bitmap;
        }
        TextPaint textPaint = xa4Var.e;
        if (wa4Var.d) {
            typeface = gl.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        eq7Var.getClass();
        xa4Var.a0 = new CharSequence[0];
        xa4Var.setContentDescription(wa4Var.c + ", " + eq7Var.c + ", " + eq7Var.d);
        xa4Var.p();
        xa4Var.requestLayout();
        xa4Var.invalidate();
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.H == cdcVar2.H && Objects.equals(cdcVar.I, cdcVar2.I) && cdcVar.j == cdcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new xa4(context, vsbVar);
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.d == cdcVar2.d) {
            return true;
        }
        return false;
    }
}
