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
public final class bwc {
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
    public final nm c;
    public float c0;
    public final ImageReceiver d;
    public final cwc d0;
    public final awc e;
    public final awc f;
    public final awc g;
    public final awc h;
    public final awc i;
    public final awc j;
    public final awc k;
    public final awc l;
    public final awc m;
    public final awc n;
    public final awc o;
    public final awc p;
    public final awc q;
    public final awc r;
    public final awc[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public bwc(cwc cwcVar, TL_wallet.nftItem nftitem) {
        e eVar = cwcVar.a;
        this.d0 = cwcVar;
        this.c = new nm(this, cwcVar, (byte) 7);
        this.d = new ImageReceiver(cwcVar.N);
        awc awcVar = new awc(0.0f, 900.0f, 0.86f);
        this.e = awcVar;
        awc awcVar2 = new awc(0.0f, 900.0f, 0.86f);
        this.f = awcVar2;
        awc awcVar3 = new awc(1.0f, 420.0f, 0.78f);
        this.g = awcVar3;
        awc awcVar4 = new awc(1.0f, 700.0f, 0.9f);
        this.h = awcVar4;
        awc awcVar5 = new awc(0.0f, 700.0f, 0.9f);
        this.i = awcVar5;
        awc awcVar6 = new awc(0.0f, 380.0f, 0.82f);
        this.j = awcVar6;
        awc awcVar7 = new awc(0.0f, 30.0f, 1.0f);
        this.k = awcVar7;
        awc awcVar8 = new awc(0.0f, 520.0f, 0.62f);
        this.l = awcVar8;
        awc awcVar9 = new awc(0.0f, 300.0f, 1.0f);
        this.m = awcVar9;
        awc awcVar10 = new awc(0.0f, 150.0f, 0.82f);
        this.n = awcVar10;
        awc awcVar11 = new awc(0.0f, 150.0f, 0.82f);
        this.o = awcVar11;
        awc awcVar12 = new awc(0.0f, 240.0f, 1.0f);
        this.p = awcVar12;
        awc awcVar13 = new awc(0.0f, 700.0f, 1.0f);
        this.q = awcVar13;
        awc awcVar14 = new awc(1.0f, 260.0f, 1.0f);
        this.r = awcVar14;
        this.s = new awc[]{awcVar, awcVar2, awcVar3, awcVar4, awcVar5, awcVar6, awcVar7, awcVar8, awcVar9, awcVar10, awcVar11, awcVar12, awcVar13, awcVar14};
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
                this.d.d0(ep5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        lrb lrbVar = new lrb(this, (byte) 20);
        nm nmVar = this.c;
        nmVar.h1 = lrbVar;
        this.d.h1 = lrbVar;
        nmVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        nm nmVar2 = this.c;
        nmVar2.v0 = false;
        nmVar2.M(1);
        this.c.d0(ep5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (cwcVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        cwc cwcVar = this.d0;
        RectF rectF = cwcVar.F;
        nm nmVar = this.c;
        Bitmap n = nmVar.n();
        if (n != null && !n.isRecycled()) {
            q49 y = nmVar.y();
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
            this.x.drawBitmap(n, (Rect) null, rectF, cwcVar.E);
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
            bq3 bq3Var = wxc.a;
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
        bq3 bq3Var2 = wxc.a;
        if (bq3Var2 == null) {
            bq3Var2 = new bq3("walletStickerOutline", true);
            wxc.a = bq3Var2;
        }
        bq3Var2.postRunnable(new q9a(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 13));
    }
}
