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
public final class dzc {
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
    public final ezc d0;
    public final czc e;
    public final czc f;
    public final czc g;
    public final czc h;
    public final czc i;
    public final czc j;
    public final czc k;
    public final czc l;
    public final czc m;
    public final czc n;
    public final czc o;
    public final czc p;
    public final czc q;
    public final czc r;
    public final czc[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public dzc(ezc ezcVar, TL_wallet.nftItem nftitem) {
        e eVar = ezcVar.a;
        this.d0 = ezcVar;
        this.c = new ul(this, ezcVar, (byte) 7);
        this.d = new ImageReceiver(ezcVar.N);
        czc czcVar = new czc(0.0f, 900.0f, 0.86f);
        this.e = czcVar;
        czc czcVar2 = new czc(0.0f, 900.0f, 0.86f);
        this.f = czcVar2;
        czc czcVar3 = new czc(1.0f, 420.0f, 0.78f);
        this.g = czcVar3;
        czc czcVar4 = new czc(1.0f, 700.0f, 0.9f);
        this.h = czcVar4;
        czc czcVar5 = new czc(0.0f, 700.0f, 0.9f);
        this.i = czcVar5;
        czc czcVar6 = new czc(0.0f, 380.0f, 0.82f);
        this.j = czcVar6;
        czc czcVar7 = new czc(0.0f, 30.0f, 1.0f);
        this.k = czcVar7;
        czc czcVar8 = new czc(0.0f, 520.0f, 0.62f);
        this.l = czcVar8;
        czc czcVar9 = new czc(0.0f, 300.0f, 1.0f);
        this.m = czcVar9;
        czc czcVar10 = new czc(0.0f, 150.0f, 0.82f);
        this.n = czcVar10;
        czc czcVar11 = new czc(0.0f, 150.0f, 0.82f);
        this.o = czcVar11;
        czc czcVar12 = new czc(0.0f, 240.0f, 1.0f);
        this.p = czcVar12;
        czc czcVar13 = new czc(0.0f, 700.0f, 1.0f);
        this.q = czcVar13;
        czc czcVar14 = new czc(1.0f, 260.0f, 1.0f);
        this.r = czcVar14;
        this.s = new czc[]{czcVar, czcVar2, czcVar3, czcVar4, czcVar5, czcVar6, czcVar7, czcVar8, czcVar9, czcVar10, czcVar11, czcVar12, czcVar13, czcVar14};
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
                this.d.d0(dr5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        ezb ezbVar = new ezb(this, (byte) 17);
        ul ulVar = this.c;
        ulVar.h1 = ezbVar;
        this.d.h1 = ezbVar;
        ulVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        ul ulVar2 = this.c;
        ulVar2.v0 = false;
        ulVar2.M(1);
        this.c.d0(dr5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (ezcVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        ezc ezcVar = this.d0;
        RectF rectF = ezcVar.F;
        ul ulVar = this.c;
        Bitmap n = ulVar.n();
        if (n != null && !n.isRecycled()) {
            l79 y = ulVar.y();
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
            this.x.drawBitmap(n, (Rect) null, rectF, ezcVar.E);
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
            vq3 vq3Var = d1d.a;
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
        vq3 vq3Var2 = d1d.a;
        if (vq3Var2 == null) {
            vq3Var2 = new vq3("walletStickerOutline", true);
            d1d.a = vq3Var2;
        }
        vq3Var2.postRunnable(new jca(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 14));
    }
}
