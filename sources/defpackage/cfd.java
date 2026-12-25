package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class cfd {
    public int[] A;
    public int[] B;
    public boolean C;
    public boolean D;
    public int E;
    Path F;
    public Bitmap G;
    public byte H;
    public long I;
    public long J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public float U;
    public float V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public final String a;
    public float a0;
    public TL_wallet.nftItem b;
    public float b0;
    public final in c;
    public float c0;
    public final ImageReceiver d;
    public final dfd d0;
    public final afd e;
    public final afd f;
    public final afd g;
    public final afd h;
    public final afd i;
    public final afd j;
    public final afd k;
    public final afd l;
    public final afd m;
    public final afd n;
    public final afd o;
    public final afd p;
    public final afd q;
    public final afd r;
    public final afd[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public cfd(dfd dfdVar, TL_wallet.nftItem nftitem) {
        e eVar = dfdVar.a;
        this.d0 = dfdVar;
        this.c = new in(this, dfdVar, (byte) 6);
        this.d = new ImageReceiver(dfdVar.Q);
        afd afdVar = new afd(0.0f, 900.0f, 0.86f);
        this.e = afdVar;
        afd afdVar2 = new afd(0.0f, 900.0f, 0.86f);
        this.f = afdVar2;
        afd afdVar3 = new afd(1.0f, 420.0f, 0.78f);
        this.g = afdVar3;
        afd afdVar4 = new afd(1.0f, 700.0f, 0.9f);
        this.h = afdVar4;
        afd afdVar5 = new afd(0.0f, 700.0f, 0.9f);
        this.i = afdVar5;
        afd afdVar6 = new afd(0.0f, 380.0f, 0.82f);
        this.j = afdVar6;
        afd afdVar7 = new afd(0.0f, 30.0f, 1.0f);
        this.k = afdVar7;
        afd afdVar8 = new afd(0.0f, 520.0f, 0.62f);
        this.l = afdVar8;
        afd afdVar9 = new afd(0.0f, 300.0f, 1.0f);
        this.m = afdVar9;
        afd afdVar10 = new afd(0.0f, 150.0f, 0.82f);
        this.n = afdVar10;
        afd afdVar11 = new afd(0.0f, 150.0f, 0.82f);
        this.o = afdVar11;
        afd afdVar12 = new afd(0.0f, 240.0f, 1.0f);
        this.p = afdVar12;
        afd afdVar13 = new afd(0.0f, 700.0f, 1.0f);
        this.q = afdVar13;
        afd afdVar14 = new afd(1.0f, 260.0f, 1.0f);
        this.r = afdVar14;
        this.s = new afd[]{afdVar, afdVar2, afdVar3, afdVar4, afdVar5, afdVar6, afdVar7, afdVar8, afdVar9, afdVar10, afdVar11, afdVar12, afdVar13, afdVar14};
        this.E = -2;
        this.V = 1.0f;
        this.c0 = 1.0f;
        this.b = nftitem;
        this.a = nftitem.address;
        ArrayList<TL_stars.StarGiftAttribute> arrayList = nftitem.gift.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i);
            i++;
            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributeBackdrop) {
                this.t = (TL_stars.starGiftAttributeBackdrop) starGiftAttribute2;
            }
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                this.d.c0(tz5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        bfd bfdVar = new bfd(this, (byte) 0);
        in inVar = this.c;
        inVar.k1 = bfdVar;
        this.d.k1 = bfdVar;
        inVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        in inVar2 = this.c;
        inVar2.y0 = false;
        inVar2.L(1);
        this.c.c0(tz5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (dfdVar.isAttachedToWindow()) {
            this.c.H();
            this.d.H();
        }
    }

    public final Bitmap a() {
        int i;
        dfd dfdVar = this.d0;
        RectF rectF = dfdVar.I;
        in inVar = this.c;
        Bitmap m = inVar.m();
        if (m != null && !m.isRecycled()) {
            vi9 x = inVar.x();
            if (x == null) {
                i = 0;
            } else {
                i = x.e0;
            }
            Bitmap bitmap = this.v;
            if (bitmap != null && this.G == m && this.E == i) {
                return this.u;
            }
            this.G = m;
            this.E = i;
            if (bitmap == null) {
                this.v = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                this.x = new Canvas(this.v);
            }
            this.v.eraseColor(0);
            rectF.set(10.0f, 10.0f, 278.0f, 278.0f);
            this.x.drawBitmap(m, (Rect) null, rectF, dfdVar.H);
            if (this.C) {
                this.D = true;
            } else {
                c();
            }
            return this.u;
        }
        return this.u;
    }

    public final boolean b() {
        byte b = this.H;
        if (b == 2 || b == 1) {
            return true;
        }
        return false;
    }

    public final void c() {
        int[] iArr;
        boolean z;
        int[] iArr2 = this.y;
        if (iArr2 == null) {
            int[] iArr3 = new int[82944];
            this.y = iArr3;
            this.z = new int[82944];
            this.A = new int[82944];
            ov3 ov3Var = ehd.a;
            this.B = new int[288];
            iArr = iArr3;
        } else {
            iArr = iArr2;
        }
        this.v.getPixels(iArr, 0, 288, 0, 0, 288, 288);
        this.C = true;
        this.D = false;
        if (this.w == null) {
            z = true;
        } else {
            z = false;
        }
        int[] iArr4 = this.y;
        int[] iArr5 = this.z;
        int[] iArr6 = this.A;
        ?? r8 = this.B;
        ov3 ov3Var2 = ehd.a;
        if (ov3Var2 == null) {
            ov3Var2 = new ov3("walletStickerOutline", true);
            ehd.a = ov3Var2;
        }
        ov3Var2.postRunnable(new zna(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
