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
public final class q3d {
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
    public final r3d d0;
    public final p3d e;
    public final p3d f;
    public final p3d g;
    public final p3d h;
    public final p3d i;
    public final p3d j;
    public final p3d k;
    public final p3d l;
    public final p3d m;
    public final p3d n;
    public final p3d o;
    public final p3d p;
    public final p3d q;
    public final p3d r;
    public final p3d[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public q3d(r3d r3dVar, TL_wallet.nftItem nftitem) {
        e eVar = r3dVar.a;
        this.d0 = r3dVar;
        this.c = new hm(this, r3dVar, (byte) 7);
        this.d = new ImageReceiver(r3dVar.N);
        p3d p3dVar = new p3d(0.0f, 900.0f, 0.86f);
        this.e = p3dVar;
        p3d p3dVar2 = new p3d(0.0f, 900.0f, 0.86f);
        this.f = p3dVar2;
        p3d p3dVar3 = new p3d(1.0f, 420.0f, 0.78f);
        this.g = p3dVar3;
        p3d p3dVar4 = new p3d(1.0f, 700.0f, 0.9f);
        this.h = p3dVar4;
        p3d p3dVar5 = new p3d(0.0f, 700.0f, 0.9f);
        this.i = p3dVar5;
        p3d p3dVar6 = new p3d(0.0f, 380.0f, 0.82f);
        this.j = p3dVar6;
        p3d p3dVar7 = new p3d(0.0f, 30.0f, 1.0f);
        this.k = p3dVar7;
        p3d p3dVar8 = new p3d(0.0f, 520.0f, 0.62f);
        this.l = p3dVar8;
        p3d p3dVar9 = new p3d(0.0f, 300.0f, 1.0f);
        this.m = p3dVar9;
        p3d p3dVar10 = new p3d(0.0f, 150.0f, 0.82f);
        this.n = p3dVar10;
        p3d p3dVar11 = new p3d(0.0f, 150.0f, 0.82f);
        this.o = p3dVar11;
        p3d p3dVar12 = new p3d(0.0f, 240.0f, 1.0f);
        this.p = p3dVar12;
        p3d p3dVar13 = new p3d(0.0f, 700.0f, 1.0f);
        this.q = p3dVar13;
        p3d p3dVar14 = new p3d(1.0f, 260.0f, 1.0f);
        this.r = p3dVar14;
        this.s = new p3d[]{p3dVar, p3dVar2, p3dVar3, p3dVar4, p3dVar5, p3dVar6, p3dVar7, p3dVar8, p3dVar9, p3dVar10, p3dVar11, p3dVar12, p3dVar13, p3dVar14};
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
                this.d.d0(vt5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        h3c h3cVar = new h3c(this, (byte) 18);
        hm hmVar = this.c;
        hmVar.h1 = h3cVar;
        this.d.h1 = h3cVar;
        hmVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        hm hmVar2 = this.c;
        hmVar2.v0 = false;
        hmVar2.M(1);
        this.c.d0(vt5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (r3dVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        r3d r3dVar = this.d0;
        RectF rectF = r3dVar.F;
        hm hmVar = this.c;
        Bitmap n = hmVar.n();
        if (n != null && !n.isRecycled()) {
            gb9 y = hmVar.y();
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
            this.x.drawBitmap(n, (Rect) null, rectF, r3dVar.E);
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
            ur3 ur3Var = r5d.a;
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
        ur3 ur3Var2 = r5d.a;
        if (ur3Var2 == null) {
            ur3Var2 = new ur3("walletStickerOutline", true);
            r5d.a = ur3Var2;
        }
        ur3Var2.postRunnable(new aga(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
