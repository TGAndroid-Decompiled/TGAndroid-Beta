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
public final class s1d {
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
    public final t1d d0;
    public final r1d e;
    public final r1d f;
    public final r1d g;
    public final r1d h;
    public final r1d i;
    public final r1d j;
    public final r1d k;
    public final r1d l;
    public final r1d m;
    public final r1d n;
    public final r1d o;
    public final r1d p;
    public final r1d q;
    public final r1d r;
    public final r1d[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public s1d(t1d t1dVar, TL_wallet.nftItem nftitem) {
        e eVar = t1dVar.a;
        this.d0 = t1dVar;
        this.c = new hm(this, t1dVar, (byte) 7);
        this.d = new ImageReceiver(t1dVar.N);
        r1d r1dVar = new r1d(0.0f, 900.0f, 0.86f);
        this.e = r1dVar;
        r1d r1dVar2 = new r1d(0.0f, 900.0f, 0.86f);
        this.f = r1dVar2;
        r1d r1dVar3 = new r1d(1.0f, 420.0f, 0.78f);
        this.g = r1dVar3;
        r1d r1dVar4 = new r1d(1.0f, 700.0f, 0.9f);
        this.h = r1dVar4;
        r1d r1dVar5 = new r1d(0.0f, 700.0f, 0.9f);
        this.i = r1dVar5;
        r1d r1dVar6 = new r1d(0.0f, 380.0f, 0.82f);
        this.j = r1dVar6;
        r1d r1dVar7 = new r1d(0.0f, 30.0f, 1.0f);
        this.k = r1dVar7;
        r1d r1dVar8 = new r1d(0.0f, 520.0f, 0.62f);
        this.l = r1dVar8;
        r1d r1dVar9 = new r1d(0.0f, 300.0f, 1.0f);
        this.m = r1dVar9;
        r1d r1dVar10 = new r1d(0.0f, 150.0f, 0.82f);
        this.n = r1dVar10;
        r1d r1dVar11 = new r1d(0.0f, 150.0f, 0.82f);
        this.o = r1dVar11;
        r1d r1dVar12 = new r1d(0.0f, 240.0f, 1.0f);
        this.p = r1dVar12;
        r1d r1dVar13 = new r1d(0.0f, 700.0f, 1.0f);
        this.q = r1dVar13;
        r1d r1dVar14 = new r1d(1.0f, 260.0f, 1.0f);
        this.r = r1dVar14;
        this.s = new r1d[]{r1dVar, r1dVar2, r1dVar3, r1dVar4, r1dVar5, r1dVar6, r1dVar7, r1dVar8, r1dVar9, r1dVar10, r1dVar11, r1dVar12, r1dVar13, r1dVar14};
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
                this.d.d0(ws5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        j1c j1cVar = new j1c(this, (byte) 18);
        hm hmVar = this.c;
        hmVar.h1 = j1cVar;
        this.d.h1 = j1cVar;
        hmVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        hm hmVar2 = this.c;
        hmVar2.v0 = false;
        hmVar2.M(1);
        this.c.d0(ws5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (t1dVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        t1d t1dVar = this.d0;
        RectF rectF = t1dVar.F;
        hm hmVar = this.c;
        Bitmap n = hmVar.n();
        if (n != null && !n.isRecycled()) {
            ia9 y = hmVar.y();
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
            this.x.drawBitmap(n, (Rect) null, rectF, t1dVar.E);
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
            er3 er3Var = u3d.a;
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
        er3 er3Var2 = u3d.a;
        if (er3Var2 == null) {
            er3Var2 = new er3("walletStickerOutline", true);
            u3d.a = er3Var2;
        }
        er3Var2.postRunnable(new xea(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
