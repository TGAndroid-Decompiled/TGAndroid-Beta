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
public final class vb4 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        xb4 xb4Var;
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
        ws5 c;
        ws5 ws5Var;
        ws5 c2;
        int i;
        ws5 ws5Var2;
        zb4 zb4Var = (zb4) view;
        zb4Var.N = z;
        Bitmap bitmap = null;
        if (gicVar instanceof xb4) {
            xb4Var = (xb4) gicVar;
        } else {
            xb4Var = null;
        }
        zb4Var.setHost(xb4Var);
        zb4Var.setScrimHidden(false);
        zb4Var.setAlpha(1.0f);
        zb4Var.setCollapse(0.0f);
        at7 at7Var = (at7) sgcVar.H;
        yb4 yb4Var = (yb4) sgcVar.I;
        ImageReceiver imageReceiver = zb4Var.b;
        if (zb4Var.J == at7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        zb4Var.J = at7Var;
        zb4Var.K = yb4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = at7Var.b;
            zc0 zc0Var = new zc0((iwb) null);
            zc0Var.j(at7Var.a, at7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = hf4.x(photo2.sizes, bm.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize x = hf4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                ws5 i2 = ws5.i(photoSize, tL_sponsoredMessage.photo);
                if (x != null && x != photoSize) {
                    ws5Var2 = ws5.i(x, tL_sponsoredMessage.photo);
                } else {
                    ws5Var2 = null;
                }
                z3 = true;
                imageReceiver.Z(i2, "48_48", ws5Var2, "48_48_b", zc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.g0(zc0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = zb4Var.c;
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
                photoSize2 = hf4.x(arrayList, bm.a1(false), false, null, false);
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
                zb4Var.L = f;
                BitmapDrawable i7 = vs5.i(arrayList);
                TLRPC.PhotoSize x2 = hf4.x(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = ws5.i(photoSize2, photo);
                } else {
                    c = ws5.c(photoSize2, document);
                }
                if (x2 != null && x2 != photoSize2) {
                    if (photo != null) {
                        c2 = ws5.i(x2, photo);
                    } else {
                        c2 = ws5.c(x2, document);
                    }
                    ws5Var = c2;
                } else {
                    ws5Var = null;
                }
                imageReceiver2.Z(c, null, ws5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.g0(null);
                z4 = false;
            }
            zb4Var.M = z4;
            zb4Var.R = bitmap;
        }
        TextPaint textPaint = zb4Var.e;
        if (yb4Var.d) {
            typeface = bm.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        at7Var.getClass();
        zb4Var.a0 = new CharSequence[0];
        zb4Var.setContentDescription(yb4Var.c + ", " + at7Var.c + ", " + at7Var.d);
        zb4Var.p();
        zb4Var.requestLayout();
        zb4Var.invalidate();
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.H == sgcVar2.H && Objects.equals(sgcVar.I, sgcVar2.I) && sgcVar.j == sgcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new zb4(context, iwbVar);
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.d == sgcVar2.d) {
            return true;
        }
        return false;
    }
}
