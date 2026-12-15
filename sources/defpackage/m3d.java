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
public final class m3d {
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
    public final n3d d0;
    public final l3d e;
    public final l3d f;
    public final l3d g;
    public final l3d h;
    public final l3d i;
    public final l3d j;
    public final l3d k;
    public final l3d l;
    public final l3d m;
    public final l3d n;
    public final l3d o;
    public final l3d p;
    public final l3d q;
    public final l3d r;
    public final l3d[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public m3d(n3d n3dVar, TL_wallet.nftItem nftitem) {
        e eVar = n3dVar.a;
        this.d0 = n3dVar;
        this.c = new hm(this, n3dVar, (byte) 7);
        this.d = new ImageReceiver(n3dVar.N);
        l3d l3dVar = new l3d(0.0f, 900.0f, 0.86f);
        this.e = l3dVar;
        l3d l3dVar2 = new l3d(0.0f, 900.0f, 0.86f);
        this.f = l3dVar2;
        l3d l3dVar3 = new l3d(1.0f, 420.0f, 0.78f);
        this.g = l3dVar3;
        l3d l3dVar4 = new l3d(1.0f, 700.0f, 0.9f);
        this.h = l3dVar4;
        l3d l3dVar5 = new l3d(0.0f, 700.0f, 0.9f);
        this.i = l3dVar5;
        l3d l3dVar6 = new l3d(0.0f, 380.0f, 0.82f);
        this.j = l3dVar6;
        l3d l3dVar7 = new l3d(0.0f, 30.0f, 1.0f);
        this.k = l3dVar7;
        l3d l3dVar8 = new l3d(0.0f, 520.0f, 0.62f);
        this.l = l3dVar8;
        l3d l3dVar9 = new l3d(0.0f, 300.0f, 1.0f);
        this.m = l3dVar9;
        l3d l3dVar10 = new l3d(0.0f, 150.0f, 0.82f);
        this.n = l3dVar10;
        l3d l3dVar11 = new l3d(0.0f, 150.0f, 0.82f);
        this.o = l3dVar11;
        l3d l3dVar12 = new l3d(0.0f, 240.0f, 1.0f);
        this.p = l3dVar12;
        l3d l3dVar13 = new l3d(0.0f, 700.0f, 1.0f);
        this.q = l3dVar13;
        l3d l3dVar14 = new l3d(1.0f, 260.0f, 1.0f);
        this.r = l3dVar14;
        this.s = new l3d[]{l3dVar, l3dVar2, l3dVar3, l3dVar4, l3dVar5, l3dVar6, l3dVar7, l3dVar8, l3dVar9, l3dVar10, l3dVar11, l3dVar12, l3dVar13, l3dVar14};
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
                this.d.d0(st5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        d3c d3cVar = new d3c(this, (byte) 18);
        hm hmVar = this.c;
        hmVar.h1 = d3cVar;
        this.d.h1 = d3cVar;
        hmVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        hm hmVar2 = this.c;
        hmVar2.v0 = false;
        hmVar2.M(1);
        this.c.d0(st5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (n3dVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        n3d n3dVar = this.d0;
        RectF rectF = n3dVar.F;
        hm hmVar = this.c;
        Bitmap n = hmVar.n();
        if (n != null && !n.isRecycled()) {
            db9 y = hmVar.y();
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
            this.x.drawBitmap(n, (Rect) null, rectF, n3dVar.E);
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
            tr3 tr3Var = n5d.a;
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
        tr3 tr3Var2 = n5d.a;
        if (tr3Var2 == null) {
            tr3Var2 = new tr3("walletStickerOutline", true);
            n5d.a = tr3Var2;
        }
        tr3Var2.postRunnable(new xfa(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
