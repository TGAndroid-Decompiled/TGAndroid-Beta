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
public final class czc {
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
    public final ul c;
    public float c0;
    public final ImageReceiver d;
    public final dzc d0;
    public final bzc e;
    public final bzc f;
    public final bzc g;
    public final bzc h;
    public final bzc i;
    public final bzc j;
    public final bzc k;
    public final bzc l;
    public final bzc m;
    public final bzc n;
    public final bzc o;
    public final bzc p;
    public final bzc q;
    public final bzc r;
    public final bzc[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public czc(dzc dzcVar, TL_wallet.nftItem nftitem) {
        e eVar = dzcVar.a;
        this.d0 = dzcVar;
        this.c = new ul(this, dzcVar, (byte) 7);
        this.d = new ImageReceiver(dzcVar.N);
        bzc bzcVar = new bzc(0.0f, 900.0f, 0.86f);
        this.e = bzcVar;
        bzc bzcVar2 = new bzc(0.0f, 900.0f, 0.86f);
        this.f = bzcVar2;
        bzc bzcVar3 = new bzc(1.0f, 420.0f, 0.78f);
        this.g = bzcVar3;
        bzc bzcVar4 = new bzc(1.0f, 700.0f, 0.9f);
        this.h = bzcVar4;
        bzc bzcVar5 = new bzc(0.0f, 700.0f, 0.9f);
        this.i = bzcVar5;
        bzc bzcVar6 = new bzc(0.0f, 380.0f, 0.82f);
        this.j = bzcVar6;
        bzc bzcVar7 = new bzc(0.0f, 30.0f, 1.0f);
        this.k = bzcVar7;
        bzc bzcVar8 = new bzc(0.0f, 520.0f, 0.62f);
        this.l = bzcVar8;
        bzc bzcVar9 = new bzc(0.0f, 300.0f, 1.0f);
        this.m = bzcVar9;
        bzc bzcVar10 = new bzc(0.0f, 150.0f, 0.82f);
        this.n = bzcVar10;
        bzc bzcVar11 = new bzc(0.0f, 150.0f, 0.82f);
        this.o = bzcVar11;
        bzc bzcVar12 = new bzc(0.0f, 240.0f, 1.0f);
        this.p = bzcVar12;
        bzc bzcVar13 = new bzc(0.0f, 700.0f, 1.0f);
        this.q = bzcVar13;
        bzc bzcVar14 = new bzc(1.0f, 260.0f, 1.0f);
        this.r = bzcVar14;
        this.s = new bzc[]{bzcVar, bzcVar2, bzcVar3, bzcVar4, bzcVar5, bzcVar6, bzcVar7, bzcVar8, bzcVar9, bzcVar10, bzcVar11, bzcVar12, bzcVar13, bzcVar14};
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
                this.d.d0(cr5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        dzb dzbVar = new dzb(this, (byte) 17);
        ul ulVar = this.c;
        ulVar.h1 = dzbVar;
        this.d.h1 = dzbVar;
        ulVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        ul ulVar2 = this.c;
        ulVar2.v0 = false;
        ulVar2.M(1);
        this.c.d0(cr5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (dzcVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        dzc dzcVar = this.d0;
        RectF rectF = dzcVar.F;
        ul ulVar = this.c;
        Bitmap n = ulVar.n();
        if (n != null && !n.isRecycled()) {
            k79 y = ulVar.y();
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
            this.x.drawBitmap(n, (Rect) null, rectF, dzcVar.E);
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
            vq3 vq3Var = c1d.a;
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
        vq3 vq3Var2 = c1d.a;
        if (vq3Var2 == null) {
            vq3Var2 = new vq3("walletStickerOutline", true);
            c1d.a = vq3Var2;
        }
        vq3Var2.postRunnable(new ica(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 14));
    }
}
