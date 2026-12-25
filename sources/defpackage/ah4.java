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
public final class ah4 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ch4 ch4Var;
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
        tz5 c;
        tz5 tz5Var;
        tz5 c2;
        int i;
        tz5 tz5Var2;
        eh4 eh4Var = (eh4) view;
        eh4Var.Q = z;
        Bitmap bitmap = null;
        if (ptcVar instanceof ch4) {
            ch4Var = (ch4) ptcVar;
        } else {
            ch4Var = null;
        }
        eh4Var.setHost(ch4Var);
        eh4Var.setScrimHidden(false);
        eh4Var.setAlpha(1.0f);
        eh4Var.setCollapse(0.0f);
        p08 p08Var = (p08) yrcVar.H;
        dh4 dh4Var = (dh4) yrcVar.I;
        ImageReceiver imageReceiver = eh4Var.b;
        if (eh4Var.M == p08Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        eh4Var.M = p08Var;
        eh4Var.N = dh4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = p08Var.b;
            le0 le0Var = new le0((z6c) null);
            le0Var.j(p08Var.a, p08Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = mk4.y(photo2.sizes, cn.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize y = mk4.y(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                tz5 i2 = tz5.i(photoSize, tL_sponsoredMessage.photo);
                if (y != null && y != photoSize) {
                    tz5Var2 = tz5.i(y, tL_sponsoredMessage.photo);
                } else {
                    tz5Var2 = null;
                }
                z3 = true;
                imageReceiver.Y(i2, "48_48", tz5Var2, "48_48_b", le0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.f0(le0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = eh4Var.c;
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
                photoSize2 = mk4.y(arrayList, cn.b1(false), false, null, false);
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
                eh4Var.O = f;
                BitmapDrawable i7 = sz5.i(arrayList);
                TLRPC.PhotoSize y2 = mk4.y(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = tz5.i(photoSize2, photo);
                } else {
                    c = tz5.c(photoSize2, document);
                }
                if (y2 != null && y2 != photoSize2) {
                    if (photo != null) {
                        c2 = tz5.i(y2, photo);
                    } else {
                        c2 = tz5.c(y2, document);
                    }
                    tz5Var = c2;
                } else {
                    tz5Var = null;
                }
                imageReceiver2.Y(c, null, tz5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.f0(null);
                z4 = false;
            }
            eh4Var.P = z4;
            eh4Var.U = bitmap;
        }
        TextPaint textPaint = eh4Var.e;
        if (dh4Var.d) {
            typeface = cn.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        p08Var.getClass();
        eh4Var.d0 = new CharSequence[0];
        eh4Var.setContentDescription(dh4Var.c + ", " + p08Var.c + ", " + p08Var.d);
        eh4Var.p();
        eh4Var.requestLayout();
        eh4Var.invalidate();
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.H == yrcVar2.H && Objects.equals(yrcVar.I, yrcVar2.I) && yrcVar.j == yrcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new eh4(context, z6cVar);
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.d == yrcVar2.d) {
            return true;
        }
        return false;
    }
}
