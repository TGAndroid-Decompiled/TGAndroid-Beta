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
public final class ua4 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        wa4 wa4Var;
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
        jq5 c;
        jq5 jq5Var;
        jq5 c2;
        int i;
        jq5 jq5Var2;
        ya4 ya4Var = (ya4) view;
        ya4Var.N = z;
        Bitmap bitmap = null;
        if (tecVar instanceof wa4) {
            wa4Var = (wa4) tecVar;
        } else {
            wa4Var = null;
        }
        ya4Var.setHost(wa4Var);
        ya4Var.setScrimHidden(false);
        ya4Var.setAlpha(1.0f);
        ya4Var.setCollapse(0.0f);
        hq7 hq7Var = (hq7) fdcVar.H;
        xa4 xa4Var = (xa4) fdcVar.I;
        ImageReceiver imageReceiver = ya4Var.b;
        if (ya4Var.J == hq7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        ya4Var.J = hq7Var;
        ya4Var.K = xa4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = hq7Var.b;
            bc0 bc0Var = new bc0((ysb) null);
            bc0Var.j(hq7Var.a, hq7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = vd4.x(photo2.sizes, gl.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize x = vd4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                jq5 i2 = jq5.i(photoSize, tL_sponsoredMessage.photo);
                if (x != null && x != photoSize) {
                    jq5Var2 = jq5.i(x, tL_sponsoredMessage.photo);
                } else {
                    jq5Var2 = null;
                }
                z3 = true;
                imageReceiver.Z(i2, "48_48", jq5Var2, "48_48_b", bc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.g0(bc0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = ya4Var.c;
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
                photoSize2 = vd4.x(arrayList, gl.Z0(false), false, null, false);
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
                ya4Var.L = f;
                BitmapDrawable i7 = iq5.i(arrayList);
                TLRPC.PhotoSize x2 = vd4.x(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = jq5.i(photoSize2, photo);
                } else {
                    c = jq5.c(photoSize2, document);
                }
                if (x2 != null && x2 != photoSize2) {
                    if (photo != null) {
                        c2 = jq5.i(x2, photo);
                    } else {
                        c2 = jq5.c(x2, document);
                    }
                    jq5Var = c2;
                } else {
                    jq5Var = null;
                }
                imageReceiver2.Z(c, null, jq5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.g0(null);
                z4 = false;
            }
            ya4Var.M = z4;
            ya4Var.R = bitmap;
        }
        TextPaint textPaint = ya4Var.e;
        if (xa4Var.d) {
            typeface = gl.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        hq7Var.getClass();
        ya4Var.a0 = new CharSequence[0];
        ya4Var.setContentDescription(xa4Var.c + ", " + hq7Var.c + ", " + hq7Var.d);
        ya4Var.p();
        ya4Var.requestLayout();
        ya4Var.invalidate();
    }

    @Override
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.H == fdcVar2.H && Objects.equals(fdcVar.I, fdcVar2.I) && fdcVar.j == fdcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new ya4(context, ysbVar);
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.d == fdcVar2.d) {
            return true;
        }
        return false;
    }
}
