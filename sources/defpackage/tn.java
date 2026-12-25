package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class tn {
    public static int m;
    public rn a;
    public Rect b;
    public ArrayList c;
    public View d;
    public long e;
    public boolean f;
    public boolean g;
    public int h;
    public boolean i;
    public ImageReceiver j;
    public int k;
    public long l;

    public static tn a(rn rnVar, boolean z, boolean z2) {
        int i = yuc.w0;
        ?? obj = new Object();
        obj.b = new Rect();
        obj.c = new ArrayList();
        obj.g = true;
        obj.k = -1;
        obj.a = rnVar;
        obj.f = z;
        obj.h = i;
        obj.i = z2;
        obj.e = System.currentTimeMillis();
        if (z2 && ml6.e(4112)) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            obj.j = imageReceiver;
            if (z) {
                imageReceiver.b = true;
            }
        }
        return obj;
    }

    public final void b(android.graphics.Canvas r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn.b(android.graphics.Canvas):void");
    }

    public final boolean c() {
        if (System.currentTimeMillis() - this.e > 2500) {
            return true;
        }
        return false;
    }

    public final void d(View view) {
        this.a.o(view);
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null) {
            imageReceiver.J();
            imageReceiver.f();
        }
    }

    public final void e(int i, int i2, int i3, int i4) {
        Rect rect = this.b;
        rect.set(i, i2, i3, i4);
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null) {
            imageReceiver.i0(rect);
        }
    }

    public final void f(View view) {
        boolean z;
        boolean z2;
        TLRPC.TL_availableReaction tL_availableReaction;
        TLRPC.Document document;
        boolean z3 = this.f;
        int i = this.h;
        rn rnVar = this.a;
        rnVar.b(view);
        this.d = view;
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null && this.i) {
            imageReceiver.H();
            TLRPC.Document document2 = rnVar.e;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
            String W = qh7.W(document2, null, null);
            if (W != null && (tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(i).r.get(W)) != null && (document = tL_availableReaction.around_animation) != null) {
                if (z3) {
                    StringBuilder sb = new StringBuilder();
                    int i2 = m;
                    m = i2 + 1;
                    imageReceiver.y1 = bxb.j(sb, i2, " ");
                    int f = w24.f();
                    TLRPC.Document document3 = tL_availableReaction.around_animation;
                    z = true;
                    imageReceiver.c0(tz5.b(tL_availableReaction.around_animation), f + "_" + f + "_pcache_compress", null, null, document3, 0);
                } else {
                    tz5 b = tz5.b(document);
                    String a = ll9.a();
                    TLRPC.Document document4 = tL_availableReaction.around_animation;
                    z = true;
                    imageReceiver.c0(b, a, null, null, document4, 0);
                }
                z2 = z;
            } else {
                z = true;
                z2 = false;
            }
            if (!z2) {
                String str = yuc.h(i).h0;
                if (str != null && (tL_messages_stickerSet = i57.e0(i).r0(str)) == null) {
                    tL_messages_stickerSet = i57.e0(i).p0(str);
                }
                if (tL_messages_stickerSet != null) {
                    int i3 = this.k;
                    if (i3 < 0) {
                        i3 = Math.abs(((int) Utilities.c.nextLong()) % tL_messages_stickerSet.documents.size());
                        this.k = i3;
                    }
                    if (z3) {
                        StringBuilder sb2 = new StringBuilder();
                        int i4 = m;
                        m = i4 + 1;
                        imageReceiver.y1 = bxb.j(sb2, i4, " ");
                        int f2 = w24.f();
                        imageReceiver.c0(tz5.b(tL_messages_stickerSet.documents.get(this.k)), f2 + "_" + f2 + "_pcache_compress", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                    } else {
                        imageReceiver.c0(tz5.b(tL_messages_stickerSet.documents.get(i3)), "60_60", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                    }
                    z2 = z;
                }
            }
            if (z2) {
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, z);
                }
                imageReceiver.L(0);
                return;
            }
            imageReceiver.f0(new vi9(2131623995, cn.M(60.0f), cn.M(60.0f), false, null));
        }
    }
}
