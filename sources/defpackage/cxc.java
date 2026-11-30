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
public final class cxc {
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
    public final nl c;
    public float c0;
    public final ImageReceiver d;
    public final dxc d0;
    public final bxc e;
    public final bxc f;
    public final bxc g;
    public final bxc h;
    public final bxc i;
    public final bxc j;
    public final bxc k;
    public final bxc l;
    public final bxc m;
    public final bxc n;
    public final bxc o;
    public final bxc p;
    public final bxc q;
    public final bxc r;
    public final bxc[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public cxc(dxc dxcVar, TL_wallet.nftItem nftitem) {
        e eVar = dxcVar.a;
        this.d0 = dxcVar;
        this.c = new nl(this, dxcVar, (byte) 7);
        this.d = new ImageReceiver(dxcVar.N);
        bxc bxcVar = new bxc(0.0f, 900.0f, 0.86f);
        this.e = bxcVar;
        bxc bxcVar2 = new bxc(0.0f, 900.0f, 0.86f);
        this.f = bxcVar2;
        bxc bxcVar3 = new bxc(1.0f, 420.0f, 0.78f);
        this.g = bxcVar3;
        bxc bxcVar4 = new bxc(1.0f, 700.0f, 0.9f);
        this.h = bxcVar4;
        bxc bxcVar5 = new bxc(0.0f, 700.0f, 0.9f);
        this.i = bxcVar5;
        bxc bxcVar6 = new bxc(0.0f, 380.0f, 0.82f);
        this.j = bxcVar6;
        bxc bxcVar7 = new bxc(0.0f, 30.0f, 1.0f);
        this.k = bxcVar7;
        bxc bxcVar8 = new bxc(0.0f, 520.0f, 0.62f);
        this.l = bxcVar8;
        bxc bxcVar9 = new bxc(0.0f, 300.0f, 1.0f);
        this.m = bxcVar9;
        bxc bxcVar10 = new bxc(0.0f, 150.0f, 0.82f);
        this.n = bxcVar10;
        bxc bxcVar11 = new bxc(0.0f, 150.0f, 0.82f);
        this.o = bxcVar11;
        bxc bxcVar12 = new bxc(0.0f, 240.0f, 1.0f);
        this.p = bxcVar12;
        bxc bxcVar13 = new bxc(0.0f, 700.0f, 1.0f);
        this.q = bxcVar13;
        bxc bxcVar14 = new bxc(1.0f, 260.0f, 1.0f);
        this.r = bxcVar14;
        this.s = new bxc[]{bxcVar, bxcVar2, bxcVar3, bxcVar4, bxcVar5, bxcVar6, bxcVar7, bxcVar8, bxcVar9, bxcVar10, bxcVar11, bxcVar12, bxcVar13, bxcVar14};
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
                this.d.d0(mp5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        dxb dxbVar = new dxb(this, (byte) 17);
        nl nlVar = this.c;
        nlVar.h1 = dxbVar;
        this.d.h1 = dxbVar;
        nlVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        nl nlVar2 = this.c;
        nlVar2.v0 = false;
        nlVar2.M(1);
        this.c.d0(mp5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (dxcVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        dxc dxcVar = this.d0;
        RectF rectF = dxcVar.F;
        nl nlVar = this.c;
        Bitmap n = nlVar.n();
        if (n != null && !n.isRecycled()) {
            p59 y = nlVar.y();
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
            this.x.drawBitmap(n, (Rect) null, rectF, dxcVar.E);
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
            hp3 hp3Var = ezc.a;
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
        hp3 hp3Var2 = ezc.a;
        if (hp3Var2 == null) {
            hp3Var2 = new hp3("walletStickerOutline", true);
            ezc.a = hp3Var2;
        }
        hp3Var2.postRunnable(new qaa(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 14));
    }
}
