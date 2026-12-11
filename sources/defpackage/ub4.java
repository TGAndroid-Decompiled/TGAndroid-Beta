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
public final class ub4 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        wb4 wb4Var;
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
        vs5 c;
        vs5 vs5Var;
        vs5 c2;
        int i;
        vs5 vs5Var2;
        yb4 yb4Var = (yb4) view;
        yb4Var.N = z;
        Bitmap bitmap = null;
        if (whcVar instanceof wb4) {
            wb4Var = (wb4) whcVar;
        } else {
            wb4Var = null;
        }
        yb4Var.setHost(wb4Var);
        yb4Var.setScrimHidden(false);
        yb4Var.setAlpha(1.0f);
        yb4Var.setCollapse(0.0f);
        ns7 ns7Var = (ns7) ggcVar.H;
        xb4 xb4Var = (xb4) ggcVar.I;
        ImageReceiver imageReceiver = yb4Var.b;
        if (yb4Var.J == ns7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        yb4Var.J = ns7Var;
        yb4Var.K = xb4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ns7Var.b;
            zc0 zc0Var = new zc0((ewb) null);
            zc0Var.j(ns7Var.a, ns7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = gf4.x(photo2.sizes, am.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize x = gf4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                vs5 i2 = vs5.i(photoSize, tL_sponsoredMessage.photo);
                if (x != null && x != photoSize) {
                    vs5Var2 = vs5.i(x, tL_sponsoredMessage.photo);
                } else {
                    vs5Var2 = null;
                }
                z3 = true;
                imageReceiver.Z(i2, "48_48", vs5Var2, "48_48_b", zc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.g0(zc0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = yb4Var.c;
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
                photoSize2 = gf4.x(arrayList, am.a1(false), false, null, false);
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
                yb4Var.L = f;
                BitmapDrawable i7 = us5.i(arrayList);
                TLRPC.PhotoSize x2 = gf4.x(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = vs5.i(photoSize2, photo);
                } else {
                    c = vs5.c(photoSize2, document);
                }
                if (x2 != null && x2 != photoSize2) {
                    if (photo != null) {
                        c2 = vs5.i(x2, photo);
                    } else {
                        c2 = vs5.c(x2, document);
                    }
                    vs5Var = c2;
                } else {
                    vs5Var = null;
                }
                imageReceiver2.Z(c, null, vs5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.g0(null);
                z4 = false;
            }
            yb4Var.M = z4;
            yb4Var.R = bitmap;
        }
        TextPaint textPaint = yb4Var.e;
        if (xb4Var.d) {
            typeface = am.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        ns7Var.getClass();
        yb4Var.a0 = new CharSequence[0];
        yb4Var.setContentDescription(xb4Var.c + ", " + ns7Var.c + ", " + ns7Var.d);
        yb4Var.p();
        yb4Var.requestLayout();
        yb4Var.invalidate();
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.H == ggcVar2.H && Objects.equals(ggcVar.I, ggcVar2.I) && ggcVar.j == ggcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new yb4(context, ewbVar);
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.d == ggcVar2.d) {
            return true;
        }
        return false;
    }
}
