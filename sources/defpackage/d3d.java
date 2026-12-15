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
public final class d3d {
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
    public final hm c;
    public float c0;
    public final ImageReceiver d;
    public final e3d d0;
    public final c3d e;
    public final c3d f;
    public final c3d g;
    public final c3d h;
    public final c3d i;
    public final c3d j;
    public final c3d k;
    public final c3d l;
    public final c3d m;
    public final c3d n;
    public final c3d o;
    public final c3d p;
    public final c3d q;
    public final c3d r;
    public final c3d[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public d3d(e3d e3dVar, TL_wallet.nftItem nftitem) {
        e eVar = e3dVar.a;
        this.d0 = e3dVar;
        this.c = new hm(this, e3dVar, (byte) 7);
        this.d = new ImageReceiver(e3dVar.N);
        c3d c3dVar = new c3d(0.0f, 900.0f, 0.86f);
        this.e = c3dVar;
        c3d c3dVar2 = new c3d(0.0f, 900.0f, 0.86f);
        this.f = c3dVar2;
        c3d c3dVar3 = new c3d(1.0f, 420.0f, 0.78f);
        this.g = c3dVar3;
        c3d c3dVar4 = new c3d(1.0f, 700.0f, 0.9f);
        this.h = c3dVar4;
        c3d c3dVar5 = new c3d(0.0f, 700.0f, 0.9f);
        this.i = c3dVar5;
        c3d c3dVar6 = new c3d(0.0f, 380.0f, 0.82f);
        this.j = c3dVar6;
        c3d c3dVar7 = new c3d(0.0f, 30.0f, 1.0f);
        this.k = c3dVar7;
        c3d c3dVar8 = new c3d(0.0f, 520.0f, 0.62f);
        this.l = c3dVar8;
        c3d c3dVar9 = new c3d(0.0f, 300.0f, 1.0f);
        this.m = c3dVar9;
        c3d c3dVar10 = new c3d(0.0f, 150.0f, 0.82f);
        this.n = c3dVar10;
        c3d c3dVar11 = new c3d(0.0f, 150.0f, 0.82f);
        this.o = c3dVar11;
        c3d c3dVar12 = new c3d(0.0f, 240.0f, 1.0f);
        this.p = c3dVar12;
        c3d c3dVar13 = new c3d(0.0f, 700.0f, 1.0f);
        this.q = c3dVar13;
        c3d c3dVar14 = new c3d(1.0f, 260.0f, 1.0f);
        this.r = c3dVar14;
        this.s = new c3d[]{c3dVar, c3dVar2, c3dVar3, c3dVar4, c3dVar5, c3dVar6, c3dVar7, c3dVar8, c3dVar9, c3dVar10, c3dVar11, c3dVar12, c3dVar13, c3dVar14};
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
                this.d.d0(qt5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        v2c v2cVar = new v2c(this, (byte) 18);
        hm hmVar = this.c;
        hmVar.h1 = v2cVar;
        this.d.h1 = v2cVar;
        hmVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        hm hmVar2 = this.c;
        hmVar2.v0 = false;
        hmVar2.M(1);
        this.c.d0(qt5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (e3dVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        e3d e3dVar = this.d0;
        RectF rectF = e3dVar.F;
        hm hmVar = this.c;
        Bitmap n = hmVar.n();
        if (n != null && !n.isRecycled()) {
            ab9 y = hmVar.y();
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
            this.x.drawBitmap(n, (Rect) null, rectF, e3dVar.E);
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
            rr3 rr3Var = d5d.a;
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
        rr3 rr3Var2 = d5d.a;
        if (rr3Var2 == null) {
            rr3Var2 = new rr3("walletStickerOutline", true);
            d5d.a = rr3Var2;
        }
        rr3Var2.postRunnable(new ufa(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
