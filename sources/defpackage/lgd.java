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
public final class lgd {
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
    public final mgd d0;
    public final kgd e;
    public final kgd f;
    public final kgd g;
    public final kgd h;
    public final kgd i;
    public final kgd j;
    public final kgd k;
    public final kgd l;
    public final kgd m;
    public final kgd n;
    public final kgd o;
    public final kgd p;
    public final kgd q;
    public final kgd r;
    public final kgd[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public lgd(mgd mgdVar, TL_wallet.nftItem nftitem) {
        e eVar = mgdVar.a;
        this.d0 = mgdVar;
        this.c = new in(this, mgdVar, (byte) 6);
        this.d = new ImageReceiver(mgdVar.Q);
        kgd kgdVar = new kgd(0.0f, 900.0f, 0.86f);
        this.e = kgdVar;
        kgd kgdVar2 = new kgd(0.0f, 900.0f, 0.86f);
        this.f = kgdVar2;
        kgd kgdVar3 = new kgd(1.0f, 420.0f, 0.78f);
        this.g = kgdVar3;
        kgd kgdVar4 = new kgd(1.0f, 700.0f, 0.9f);
        this.h = kgdVar4;
        kgd kgdVar5 = new kgd(0.0f, 700.0f, 0.9f);
        this.i = kgdVar5;
        kgd kgdVar6 = new kgd(0.0f, 380.0f, 0.82f);
        this.j = kgdVar6;
        kgd kgdVar7 = new kgd(0.0f, 30.0f, 1.0f);
        this.k = kgdVar7;
        kgd kgdVar8 = new kgd(0.0f, 520.0f, 0.62f);
        this.l = kgdVar8;
        kgd kgdVar9 = new kgd(0.0f, 300.0f, 1.0f);
        this.m = kgdVar9;
        kgd kgdVar10 = new kgd(0.0f, 150.0f, 0.82f);
        this.n = kgdVar10;
        kgd kgdVar11 = new kgd(0.0f, 150.0f, 0.82f);
        this.o = kgdVar11;
        kgd kgdVar12 = new kgd(0.0f, 240.0f, 1.0f);
        this.p = kgdVar12;
        kgd kgdVar13 = new kgd(0.0f, 700.0f, 1.0f);
        this.q = kgdVar13;
        kgd kgdVar14 = new kgd(1.0f, 260.0f, 1.0f);
        this.r = kgdVar14;
        this.s = new kgd[]{kgdVar, kgdVar2, kgdVar3, kgdVar4, kgdVar5, kgdVar6, kgdVar7, kgdVar8, kgdVar9, kgdVar10, kgdVar11, kgdVar12, kgdVar13, kgdVar14};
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
                this.d.c0(xz5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        red redVar = new red(this, (byte) 1);
        in inVar = this.c;
        inVar.k1 = redVar;
        this.d.k1 = redVar;
        inVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        in inVar2 = this.c;
        inVar2.y0 = false;
        inVar2.L(1);
        this.c.c0(xz5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (mgdVar.isAttachedToWindow()) {
            this.c.H();
            this.d.H();
        }
    }

    public final Bitmap a() {
        int i;
        mgd mgdVar = this.d0;
        RectF rectF = mgdVar.I;
        in inVar = this.c;
        Bitmap m = inVar.m();
        if (m != null && !m.isRecycled()) {
            vj9 x = inVar.x();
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
            this.x.drawBitmap(m, (Rect) null, rectF, mgdVar.H);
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
            qv3 qv3Var = nid.a;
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
        qv3 qv3Var2 = nid.a;
        if (qv3Var2 == null) {
            qv3Var2 = new qv3("walletStickerOutline", true);
            nid.a = qv3Var2;
        }
        qv3Var2.postRunnable(new zoa(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
