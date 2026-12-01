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
public final class dyc {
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
    public final eyc d0;
    public final cyc e;
    public final cyc f;
    public final cyc g;
    public final cyc h;
    public final cyc i;
    public final cyc j;
    public final cyc k;
    public final cyc l;
    public final cyc m;
    public final cyc n;
    public final cyc o;
    public final cyc p;
    public final cyc q;
    public final cyc r;
    public final cyc[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public dyc(eyc eycVar, TL_wallet.nftItem nftitem) {
        e eVar = eycVar.a;
        this.d0 = eycVar;
        this.c = new ml(this, eycVar, (byte) 7);
        this.d = new ImageReceiver(eycVar.N);
        cyc cycVar = new cyc(0.0f, 900.0f, 0.86f);
        this.e = cycVar;
        cyc cycVar2 = new cyc(0.0f, 900.0f, 0.86f);
        this.f = cycVar2;
        cyc cycVar3 = new cyc(1.0f, 420.0f, 0.78f);
        this.g = cycVar3;
        cyc cycVar4 = new cyc(1.0f, 700.0f, 0.9f);
        this.h = cycVar4;
        cyc cycVar5 = new cyc(0.0f, 700.0f, 0.9f);
        this.i = cycVar5;
        cyc cycVar6 = new cyc(0.0f, 380.0f, 0.82f);
        this.j = cycVar6;
        cyc cycVar7 = new cyc(0.0f, 30.0f, 1.0f);
        this.k = cycVar7;
        cyc cycVar8 = new cyc(0.0f, 520.0f, 0.62f);
        this.l = cycVar8;
        cyc cycVar9 = new cyc(0.0f, 300.0f, 1.0f);
        this.m = cycVar9;
        cyc cycVar10 = new cyc(0.0f, 150.0f, 0.82f);
        this.n = cycVar10;
        cyc cycVar11 = new cyc(0.0f, 150.0f, 0.82f);
        this.o = cycVar11;
        cyc cycVar12 = new cyc(0.0f, 240.0f, 1.0f);
        this.p = cycVar12;
        cyc cycVar13 = new cyc(0.0f, 700.0f, 1.0f);
        this.q = cycVar13;
        cyc cycVar14 = new cyc(1.0f, 260.0f, 1.0f);
        this.r = cycVar14;
        this.s = new cyc[]{cycVar, cycVar2, cycVar3, cycVar4, cycVar5, cycVar6, cycVar7, cycVar8, cycVar9, cycVar10, cycVar11, cycVar12, cycVar13, cycVar14};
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
                this.d.d0(iq5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        vxb vxbVar = new vxb(this, (byte) 18);
        ml mlVar = this.c;
        mlVar.h1 = vxbVar;
        this.d.h1 = vxbVar;
        mlVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        ml mlVar2 = this.c;
        mlVar2.v0 = false;
        mlVar2.M(1);
        this.c.d0(iq5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (eycVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        eyc eycVar = this.d0;
        RectF rectF = eycVar.F;
        ml mlVar = this.c;
        Bitmap n = mlVar.n();
        if (n != null && !n.isRecycled()) {
            o69 y = mlVar.y();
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
            this.x.drawBitmap(n, (Rect) null, rectF, eycVar.E);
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
            aq3 aq3Var = e0d.a;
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
        aq3 aq3Var2 = e0d.a;
        if (aq3Var2 == null) {
            aq3Var2 = new aq3("walletStickerOutline", true);
            e0d.a = aq3Var2;
        }
        aq3Var2.postRunnable(new qba(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 14));
    }
}
