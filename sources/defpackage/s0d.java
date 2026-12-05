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
public final class s0d {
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
    public final vl c;
    public float c0;
    public final ImageReceiver d;
    public final t0d d0;
    public final r0d e;
    public final r0d f;
    public final r0d g;
    public final r0d h;
    public final r0d i;
    public final r0d j;
    public final r0d k;
    public final r0d l;
    public final r0d m;
    public final r0d n;
    public final r0d o;
    public final r0d p;
    public final r0d q;
    public final r0d r;
    public final r0d[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public s0d(t0d t0dVar, TL_wallet.nftItem nftitem) {
        e eVar = t0dVar.a;
        this.d0 = t0dVar;
        this.c = new vl(this, t0dVar, (byte) 7);
        this.d = new ImageReceiver(t0dVar.N);
        r0d r0dVar = new r0d(0.0f, 900.0f, 0.86f);
        this.e = r0dVar;
        r0d r0dVar2 = new r0d(0.0f, 900.0f, 0.86f);
        this.f = r0dVar2;
        r0d r0dVar3 = new r0d(1.0f, 420.0f, 0.78f);
        this.g = r0dVar3;
        r0d r0dVar4 = new r0d(1.0f, 700.0f, 0.9f);
        this.h = r0dVar4;
        r0d r0dVar5 = new r0d(0.0f, 700.0f, 0.9f);
        this.i = r0dVar5;
        r0d r0dVar6 = new r0d(0.0f, 380.0f, 0.82f);
        this.j = r0dVar6;
        r0d r0dVar7 = new r0d(0.0f, 30.0f, 1.0f);
        this.k = r0dVar7;
        r0d r0dVar8 = new r0d(0.0f, 520.0f, 0.62f);
        this.l = r0dVar8;
        r0d r0dVar9 = new r0d(0.0f, 300.0f, 1.0f);
        this.m = r0dVar9;
        r0d r0dVar10 = new r0d(0.0f, 150.0f, 0.82f);
        this.n = r0dVar10;
        r0d r0dVar11 = new r0d(0.0f, 150.0f, 0.82f);
        this.o = r0dVar11;
        r0d r0dVar12 = new r0d(0.0f, 240.0f, 1.0f);
        this.p = r0dVar12;
        r0d r0dVar13 = new r0d(0.0f, 700.0f, 1.0f);
        this.q = r0dVar13;
        r0d r0dVar14 = new r0d(1.0f, 260.0f, 1.0f);
        this.r = r0dVar14;
        this.s = new r0d[]{r0dVar, r0dVar2, r0dVar3, r0dVar4, r0dVar5, r0dVar6, r0dVar7, r0dVar8, r0dVar9, r0dVar10, r0dVar11, r0dVar12, r0dVar13, r0dVar14};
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
                this.d.d0(lr5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        t0c t0cVar = new t0c(this, (byte) 17);
        vl vlVar = this.c;
        vlVar.h1 = t0cVar;
        this.d.h1 = t0cVar;
        vlVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        vl vlVar2 = this.c;
        vlVar2.v0 = false;
        vlVar2.M(1);
        this.c.d0(lr5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (t0dVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        t0d t0dVar = this.d0;
        RectF rectF = t0dVar.F;
        vl vlVar = this.c;
        Bitmap n = vlVar.n();
        if (n != null && !n.isRecycled()) {
            u89 y = vlVar.y();
            if (y == null) {
                i = 0;
            } else {
                i = y.b0;
            }
            Bitmap bitmap = this.v;
            if (bitmap != null && this.G == n && this.E == i) {
                return this.u;
            }
            this.G = n;
            this.E = i;
            if (bitmap == null) {
                this.v = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                this.x = new Canvas(this.v);
            }
            this.v.eraseColor(0);
            rectF.set(10.0f, 10.0f, 278.0f, 278.0f);
            this.x.drawBitmap(n, (Rect) null, rectF, t0dVar.E);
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
            wq3 wq3Var = s2d.a;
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
        wq3 wq3Var2 = s2d.a;
        if (wq3Var2 == null) {
            wq3Var2 = new wq3("walletStickerOutline", true);
            s2d.a = wq3Var2;
        }
        wq3Var2.postRunnable(new rda(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
