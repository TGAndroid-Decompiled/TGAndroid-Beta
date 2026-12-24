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
public final class ch4 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        eh4 eh4Var;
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
        xz5 c;
        xz5 xz5Var;
        xz5 c2;
        int i;
        xz5 xz5Var2;
        gh4 gh4Var = (gh4) view;
        gh4Var.Q = z;
        Bitmap bitmap = null;
        if (yucVar instanceof eh4) {
            eh4Var = (eh4) yucVar;
        } else {
            eh4Var = null;
        }
        gh4Var.setHost(eh4Var);
        gh4Var.setScrimHidden(false);
        gh4Var.setAlpha(1.0f);
        gh4Var.setCollapse(0.0f);
        d18 d18Var = (d18) htcVar.H;
        fh4 fh4Var = (fh4) htcVar.I;
        ImageReceiver imageReceiver = gh4Var.b;
        if (gh4Var.M == d18Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        gh4Var.M = d18Var;
        gh4Var.N = fh4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = d18Var.b;
            le0 le0Var = new le0((h8c) null);
            le0Var.j(d18Var.a, d18Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = ok4.y(photo2.sizes, cn.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize y = ok4.y(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                xz5 i2 = xz5.i(photoSize, tL_sponsoredMessage.photo);
                if (y != null && y != photoSize) {
                    xz5Var2 = xz5.i(y, tL_sponsoredMessage.photo);
                } else {
                    xz5Var2 = null;
                }
                z3 = true;
                imageReceiver.Y(i2, "48_48", xz5Var2, "48_48_b", le0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.f0(le0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = gh4Var.c;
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
                photoSize2 = ok4.y(arrayList, cn.b1(false), false, null, false);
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
                gh4Var.O = f;
                BitmapDrawable i7 = wz5.i(arrayList);
                TLRPC.PhotoSize y2 = ok4.y(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = xz5.i(photoSize2, photo);
                } else {
                    c = xz5.c(photoSize2, document);
                }
                if (y2 != null && y2 != photoSize2) {
                    if (photo != null) {
                        c2 = xz5.i(y2, photo);
                    } else {
                        c2 = xz5.c(y2, document);
                    }
                    xz5Var = c2;
                } else {
                    xz5Var = null;
                }
                imageReceiver2.Y(c, null, xz5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.f0(null);
                z4 = false;
            }
            gh4Var.P = z4;
            gh4Var.U = bitmap;
        }
        TextPaint textPaint = gh4Var.e;
        if (fh4Var.d) {
            typeface = cn.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        d18Var.getClass();
        gh4Var.d0 = new CharSequence[0];
        gh4Var.setContentDescription(fh4Var.c + ", " + d18Var.c + ", " + d18Var.d);
        gh4Var.p();
        gh4Var.requestLayout();
        gh4Var.invalidate();
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (htcVar.H == htcVar2.H && Objects.equals(htcVar.I, htcVar2.I) && htcVar.j == htcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new gh4(context, h8cVar);
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.d == htcVar2.d) {
            return true;
        }
        return false;
    }
}
