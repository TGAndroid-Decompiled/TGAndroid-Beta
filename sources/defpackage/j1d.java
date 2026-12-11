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
public final class j1d {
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
    public final gm c;
    public float c0;
    public final ImageReceiver d;
    public final k1d d0;
    public final i1d e;
    public final i1d f;
    public final i1d g;
    public final i1d h;
    public final i1d i;
    public final i1d j;
    public final i1d k;
    public final i1d l;
    public final i1d m;
    public final i1d n;
    public final i1d o;
    public final i1d p;
    public final i1d q;
    public final i1d r;
    public final i1d[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public j1d(k1d k1dVar, TL_wallet.nftItem nftitem) {
        e eVar = k1dVar.a;
        this.d0 = k1dVar;
        this.c = new gm(this, k1dVar, (byte) 7);
        this.d = new ImageReceiver(k1dVar.N);
        i1d i1dVar = new i1d(0.0f, 900.0f, 0.86f);
        this.e = i1dVar;
        i1d i1dVar2 = new i1d(0.0f, 900.0f, 0.86f);
        this.f = i1dVar2;
        i1d i1dVar3 = new i1d(1.0f, 420.0f, 0.78f);
        this.g = i1dVar3;
        i1d i1dVar4 = new i1d(1.0f, 700.0f, 0.9f);
        this.h = i1dVar4;
        i1d i1dVar5 = new i1d(0.0f, 700.0f, 0.9f);
        this.i = i1dVar5;
        i1d i1dVar6 = new i1d(0.0f, 380.0f, 0.82f);
        this.j = i1dVar6;
        i1d i1dVar7 = new i1d(0.0f, 30.0f, 1.0f);
        this.k = i1dVar7;
        i1d i1dVar8 = new i1d(0.0f, 520.0f, 0.62f);
        this.l = i1dVar8;
        i1d i1dVar9 = new i1d(0.0f, 300.0f, 1.0f);
        this.m = i1dVar9;
        i1d i1dVar10 = new i1d(0.0f, 150.0f, 0.82f);
        this.n = i1dVar10;
        i1d i1dVar11 = new i1d(0.0f, 150.0f, 0.82f);
        this.o = i1dVar11;
        i1d i1dVar12 = new i1d(0.0f, 240.0f, 1.0f);
        this.p = i1dVar12;
        i1d i1dVar13 = new i1d(0.0f, 700.0f, 1.0f);
        this.q = i1dVar13;
        i1d i1dVar14 = new i1d(1.0f, 260.0f, 1.0f);
        this.r = i1dVar14;
        this.s = new i1d[]{i1dVar, i1dVar2, i1dVar3, i1dVar4, i1dVar5, i1dVar6, i1dVar7, i1dVar8, i1dVar9, i1dVar10, i1dVar11, i1dVar12, i1dVar13, i1dVar14};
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
                this.d.d0(vs5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        cyb cybVar = new cyb(this, (byte) 19);
        gm gmVar = this.c;
        gmVar.h1 = cybVar;
        this.d.h1 = cybVar;
        gmVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        gm gmVar2 = this.c;
        gmVar2.v0 = false;
        gmVar2.M(1);
        this.c.d0(vs5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (k1dVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        k1d k1dVar = this.d0;
        RectF rectF = k1dVar.F;
        gm gmVar = this.c;
        Bitmap n = gmVar.n();
        if (n != null && !n.isRecycled()) {
            z99 y = gmVar.y();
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
            this.x.drawBitmap(n, (Rect) null, rectF, k1dVar.E);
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
            dr3 dr3Var = k3d.a;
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
        dr3 dr3Var2 = k3d.a;
        if (dr3Var2 == null) {
            dr3Var2 = new dr3("walletStickerOutline", true);
            k3d.a = dr3Var2;
        }
        dr3Var2.postRunnable(new pea(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
