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
public final class gyc {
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
    public final ml c;
    public float c0;
    public final ImageReceiver d;
    public final hyc d0;
    public final fyc e;
    public final fyc f;
    public final fyc g;
    public final fyc h;
    public final fyc i;
    public final fyc j;
    public final fyc k;
    public final fyc l;
    public final fyc m;
    public final fyc n;
    public final fyc o;
    public final fyc p;
    public final fyc q;
    public final fyc r;
    public final fyc[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public gyc(hyc hycVar, TL_wallet.nftItem nftitem) {
        e eVar = hycVar.a;
        this.d0 = hycVar;
        this.c = new ml(this, hycVar, (byte) 7);
        this.d = new ImageReceiver(hycVar.N);
        fyc fycVar = new fyc(0.0f, 900.0f, 0.86f);
        this.e = fycVar;
        fyc fycVar2 = new fyc(0.0f, 900.0f, 0.86f);
        this.f = fycVar2;
        fyc fycVar3 = new fyc(1.0f, 420.0f, 0.78f);
        this.g = fycVar3;
        fyc fycVar4 = new fyc(1.0f, 700.0f, 0.9f);
        this.h = fycVar4;
        fyc fycVar5 = new fyc(0.0f, 700.0f, 0.9f);
        this.i = fycVar5;
        fyc fycVar6 = new fyc(0.0f, 380.0f, 0.82f);
        this.j = fycVar6;
        fyc fycVar7 = new fyc(0.0f, 30.0f, 1.0f);
        this.k = fycVar7;
        fyc fycVar8 = new fyc(0.0f, 520.0f, 0.62f);
        this.l = fycVar8;
        fyc fycVar9 = new fyc(0.0f, 300.0f, 1.0f);
        this.m = fycVar9;
        fyc fycVar10 = new fyc(0.0f, 150.0f, 0.82f);
        this.n = fycVar10;
        fyc fycVar11 = new fyc(0.0f, 150.0f, 0.82f);
        this.o = fycVar11;
        fyc fycVar12 = new fyc(0.0f, 240.0f, 1.0f);
        this.p = fycVar12;
        fyc fycVar13 = new fyc(0.0f, 700.0f, 1.0f);
        this.q = fycVar13;
        fyc fycVar14 = new fyc(1.0f, 260.0f, 1.0f);
        this.r = fycVar14;
        this.s = new fyc[]{fycVar, fycVar2, fycVar3, fycVar4, fycVar5, fycVar6, fycVar7, fycVar8, fycVar9, fycVar10, fycVar11, fycVar12, fycVar13, fycVar14};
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
                this.d.d0(jq5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        yxb yxbVar = new yxb(this, (byte) 18);
        ml mlVar = this.c;
        mlVar.h1 = yxbVar;
        this.d.h1 = yxbVar;
        mlVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        ml mlVar2 = this.c;
        mlVar2.v0 = false;
        mlVar2.M(1);
        this.c.d0(jq5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (hycVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        hyc hycVar = this.d0;
        RectF rectF = hycVar.F;
        ml mlVar = this.c;
        Bitmap n = mlVar.n();
        if (n != null && !n.isRecycled()) {
            r69 y = mlVar.y();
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
            this.x.drawBitmap(n, (Rect) null, rectF, hycVar.E);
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
            bq3 bq3Var = h0d.a;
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
        bq3 bq3Var2 = h0d.a;
        if (bq3Var2 == null) {
            bq3Var2 = new bq3("walletStickerOutline", true);
            h0d.a = bq3Var2;
        }
        bq3Var2.postRunnable(new tba(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 14));
    }
}
