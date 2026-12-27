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
public final class tze {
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
    public final gn c;
    public float c0;
    public final ImageReceiver d;
    public final uze d0;
    public final sze e;
    public final sze f;
    public final sze g;
    public final sze h;
    public final sze i;
    public final sze j;
    public final sze k;
    public final sze l;
    public final sze m;
    public final sze n;
    public final sze o;
    public final sze p;
    public final sze q;
    public final sze r;
    public final sze[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public tze(uze uzeVar, TL_wallet.nftItem nftitem) {
        e eVar = uzeVar.a;
        this.d0 = uzeVar;
        this.c = new gn(this, uzeVar, (byte) 6);
        this.d = new ImageReceiver(uzeVar.Q);
        sze szeVar = new sze(0.0f, 900.0f, 0.86f);
        this.e = szeVar;
        sze szeVar2 = new sze(0.0f, 900.0f, 0.86f);
        this.f = szeVar2;
        sze szeVar3 = new sze(1.0f, 420.0f, 0.78f);
        this.g = szeVar3;
        sze szeVar4 = new sze(1.0f, 700.0f, 0.9f);
        this.h = szeVar4;
        sze szeVar5 = new sze(0.0f, 700.0f, 0.9f);
        this.i = szeVar5;
        sze szeVar6 = new sze(0.0f, 380.0f, 0.82f);
        this.j = szeVar6;
        sze szeVar7 = new sze(0.0f, 30.0f, 1.0f);
        this.k = szeVar7;
        sze szeVar8 = new sze(0.0f, 520.0f, 0.62f);
        this.l = szeVar8;
        sze szeVar9 = new sze(0.0f, 300.0f, 1.0f);
        this.m = szeVar9;
        sze szeVar10 = new sze(0.0f, 150.0f, 0.82f);
        this.n = szeVar10;
        sze szeVar11 = new sze(0.0f, 150.0f, 0.82f);
        this.o = szeVar11;
        sze szeVar12 = new sze(0.0f, 240.0f, 1.0f);
        this.p = szeVar12;
        sze szeVar13 = new sze(0.0f, 700.0f, 1.0f);
        this.q = szeVar13;
        sze szeVar14 = new sze(1.0f, 260.0f, 1.0f);
        this.r = szeVar14;
        this.s = new sze[]{szeVar, szeVar2, szeVar3, szeVar4, szeVar5, szeVar6, szeVar7, szeVar8, szeVar9, szeVar10, szeVar11, szeVar12, szeVar13, szeVar14};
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
                this.d.c0(oz5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        xxe xxeVar = new xxe(this, (byte) 2);
        gn gnVar = this.c;
        gnVar.k1 = xxeVar;
        this.d.k1 = xxeVar;
        gnVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        gn gnVar2 = this.c;
        gnVar2.y0 = false;
        gnVar2.L(1);
        this.c.c0(oz5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (uzeVar.isAttachedToWindow()) {
            this.c.H();
            this.d.H();
        }
    }

    public final Bitmap a() {
        int i;
        uze uzeVar = this.d0;
        RectF rectF = uzeVar.I;
        gn gnVar = this.c;
        Bitmap m = gnVar.m();
        if (m != null && !m.isRecycled()) {
            qj9 x = gnVar.x();
            if (x == null) {
                i = 0;
            } else {
                i = x.e0;
            }
            Bitmap bitmap = this.v;
            if (bitmap != null && this.G == m && this.E == i) {
                return this.u;
            }
            this.G = m;
            this.E = i;
            if (bitmap == null) {
                this.v = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                this.x = new Canvas(this.v);
            }
            this.v.eraseColor(0);
            rectF.set(10.0f, 10.0f, 278.0f, 278.0f);
            this.x.drawBitmap(m, (Rect) null, rectF, uzeVar.H);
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
            kv3 kv3Var = v1f.a;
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
        kv3 kv3Var2 = v1f.a;
        if (kv3Var2 == null) {
            kv3Var2 = new kv3("walletStickerOutline", true);
            v1f.a = kv3Var2;
        }
        kv3Var2.postRunnable(new roa(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
