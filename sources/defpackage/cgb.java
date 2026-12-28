package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class cgb extends View implements tie {
    public static Object M;
    public static Vector N;
    public float H;
    public int I;
    public CharSequence J;
    public int K;
    public ValueAnimator L;
    public final x73 a;
    public final TextPaint b;
    public final PorterDuffColorFilter c;
    public StaticLayout d;
    public float e;
    public jn f;
    public final qh6 h;
    private final Path n;
    public final ArrayList r;
    public final ArrayList s;
    public boolean w;
    public boolean x;
    public final Object y;

    public cgb(Context context, int i, TLObject tLObject, Object obj, boolean z, ArrayList arrayList, x73 x73Var) {
        super(context);
        Vector vector;
        this.K = -12;
        this.a = x73Var;
        setMinimumWidth(nm.M(196.0f));
        setPadding(nm.M(13.0f), nm.M(8.0f), nm.M(13.0f), nm.M(8.0f));
        int i2 = aje.c6;
        wu9 W = aje.W(aje.u0(i2, x73Var), 0, 8);
        yje M2 = cke.M(i2);
        setBackground(W);
        cke.j(this, W, null, M2, x73Var);
        setClickable(true);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setTextSize(nm.M(13.0f));
        int i3 = aje.y8;
        textPaint.setColor(aje.u0(i3, x73Var));
        this.c = new PorterDuffColorFilter(aje.u0(i3, x73Var), PorterDuff.Mode.SRC_IN);
        qh6 qh6Var = new qh6(x73Var);
        this.h = qh6Var;
        qh6Var.setCallback(this);
        qh6Var.g(aje.q1(0.2f, -1), aje.q1(0.05f, -1));
        Path path = new Path();
        this.n = path;
        qh6Var.m(path);
        qh6Var.k(4.0f);
        boolean[] zArr = {true};
        this.y = obj;
        if (z) {
            this.r = new ArrayList();
            this.s = new ArrayList();
            this.w = false;
            this.x = false;
            ?? tLMethod = new TLMethod();
            if (tLObject instanceof TLRPC.Photo) {
                TLRPC.Photo photo = (TLRPC.Photo) tLObject;
                ?? tLObject2 = new TLObject();
                f6c f6cVar = new f6c((byte) 0);
                tLObject2.id = f6cVar;
                f6cVar.id = photo.id;
                f6cVar.access_hash = photo.access_hash;
                byte[] bArr = photo.file_reference;
                f6cVar.file_reference = bArr;
                if (bArr == null) {
                    f6cVar.file_reference = new byte[0];
                }
                tLMethod.media = tLObject2;
            } else if (tLObject instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) tLObject;
                ?? tLObject3 = new TLObject();
                i3c i3cVar = new i3c((byte) 0);
                tLObject3.id = i3cVar;
                i3cVar.id = document.id;
                i3cVar.access_hash = document.access_hash;
                byte[] bArr2 = document.file_reference;
                i3cVar.file_reference = bArr2;
                if (bArr2 == null) {
                    i3cVar.file_reference = new byte[0];
                }
                tLMethod.media = tLObject3;
            }
            vv0 vv0Var = new vv0(this, obj, arrayList, zArr, i);
            if (M == obj && (vector = N) != null) {
                zArr[0] = false;
                vv0Var.run(vector, null);
                return;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new vi(obj, i, (Object) tLMethod, vv0Var, (byte) 10));
            return;
        }
        this.w = true;
        this.x = false;
        ArrayList arrayList2 = new ArrayList();
        this.s = arrayList2;
        arrayList2.addAll(arrayList);
        if (this.s.size() == 1) {
            sy6.e0(i).n0((x7c) this.s.get(0), 0, false, false, new bgb(this, (byte) 0));
            return;
        }
        set(this.s.size());
        a(false);
    }

    private void set(rrc rrcVar) {
        CharSequence charSequence;
        String M0;
        SpannableString spannableString = new SpannableString("x " + rrcVar.set.title);
        spannableString.setSpan(new at4(aje.Rc, this.h.a), 0, spannableString.length(), 33);
        spannableString.setSpan(new a3f(nm.o()), 0, spannableString.length(), 33);
        TLRPC.Document document = rrcVar.cover;
        if (document == null && (rrcVar instanceof trc)) {
            ArrayList<TLRPC.Document> arrayList = ((trc) rrcVar).documents;
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i).id == rrcVar.set.thumb_document_id) {
                    document = arrayList.get(i);
                }
            }
            if (document == null && !arrayList.isEmpty()) {
                document = arrayList.get(0);
            }
        }
        if (document != null) {
            spannableString.setSpan(new nn(document, this.b.getFontMetricsInt()), 0, 1, 33);
            charSequence = spannableString;
        } else {
            charSequence = spannableString.subSequence(2, spannableString.length());
        }
        if (this.w) {
            if (this.x) {
                M0 = ki6.M0(2131744145, null);
            } else {
                M0 = ki6.M0(2131744150, null);
            }
        } else {
            M0 = ki6.M0(2131744142, null);
        }
        setText(nm.L2(M0, charSequence, "%s"));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z) {
            boolean z2 = false;
            this.L = ValueAnimator.ofFloat(this.H, 1.0f);
            if (this.d == null || Math.abs(getMeasuredHeight() - (getPaddingBottom() + (this.d.getHeight() + getPaddingTop()))) > nm.M(3.0f)) {
                z2 = true;
            }
            this.L.addUpdateListener(new e40(this, z2, (byte) 9));
            this.L.setInterpolator(h63.h);
            this.L.setStartDelay(150L);
            this.L.setDuration(400L);
            this.L.start();
            return;
        }
        this.H = 1.0f;
        invalidate();
        post(new zya(this, (byte) 27));
    }

    public final void b(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        set(tL_messages_stickerSet);
        a(false);
    }

    public final void c(TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        int size;
        if (!(tLObject instanceof Vector)) {
            return;
        }
        Vector vector = (Vector) tLObject;
        M = obj;
        N = vector;
        int i3 = 0;
        while (true) {
            int size2 = vector.objects.size();
            arrayList2 = this.s;
            arrayList3 = this.r;
            if (i3 >= size2) {
                break;
            }
            rrc rrcVar = (rrc) vector.objects.get(i3);
            arrayList3.add(rrcVar);
            TLRPC.StickerSet stickerSet = rrcVar.set;
            if (stickerSet != null) {
                arrayList2.add(sy6.c0(stickerSet));
                TLRPC.StickerSet stickerSet2 = rrcVar.set;
                if (stickerSet2.emojis) {
                    this.w = true;
                } else if (!stickerSet2.masks) {
                    this.x = true;
                }
            }
            i3++;
        }
        if (arrayList != null) {
            i2 = arrayList.size();
        } else {
            i2 = 0;
        }
        if (arrayList3 == null) {
            size = 0;
        } else {
            size = arrayList3.size();
        }
        int i4 = i2 + size;
        if (arrayList2 != null && arrayList != null && !arrayList.isEmpty()) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                x7c x7cVar = (x7c) arrayList.get(i5);
                long j = x7cVar.id;
                int i6 = 0;
                while (true) {
                    if (i6 < arrayList2.size()) {
                        if (((x7c) arrayList2.get(i6)).id != j) {
                            i6++;
                        }
                    } else {
                        arrayList2.add(x7cVar);
                        break;
                    }
                }
            }
            this.w = true;
        }
        if (i4 == 1) {
            if (arrayList3.size() >= 1) {
                set((rrc) arrayList3.get(0));
            } else if (arrayList != null && arrayList.size() >= 1) {
                zArr[0] = false;
                sy6.e0(i).n0((x7c) arrayList.get(0), 0, false, false, new bgb(this, (byte) 1));
                return;
            } else {
                set(0);
            }
        } else {
            set(i4);
        }
        a(zArr[0]);
    }

    public final void d(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        set(tL_messages_stickerSet);
        a(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float f = this.H;
        if (f < 1.0f) {
            qh6 qh6Var = this.h;
            qh6Var.setAlpha((int) ((1.0f - f) * 255.0f));
            this.n.rewind();
            Path path = this.n;
            float paddingLeft = getPaddingLeft();
            float paddingTop = getPaddingTop();
            float measuredWidth = getMeasuredWidth() - getPaddingRight();
            int paddingTop2 = getPaddingTop();
            Path.Direction direction = Path.Direction.CW;
            path.addRect(paddingLeft, paddingTop, measuredWidth, nm.M(12.0f) + paddingTop2, direction);
            this.n.addRect(getPaddingLeft(), nm.M(16.0f) + getPaddingTop(), (((getMeasuredWidth() - getPaddingRight()) - getPaddingLeft()) * 0.46f) + getPaddingLeft(), nm.M(28.0f) + getPaddingTop(), direction);
            qh6Var.draw(canvas);
            invalidate();
        }
        if (this.d != null) {
            float f2 = 0.0f;
            if (this.H > 0.0f) {
                canvas.save();
                float paddingLeft2 = getPaddingLeft();
                if (!ki6.a0) {
                    f2 = this.e;
                }
                canvas.translate(paddingLeft2 - f2, getPaddingTop());
                this.b.setAlpha((int) (this.H * 255.0f));
                this.d.draw(canvas);
                nn.drawAnimatedEmojis(canvas, this.d, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, this.H, this.c);
                canvas.restore();
            }
        }
    }

    public e24 getAlert() {
        ArrayList arrayList = this.s;
        if (arrayList == null) {
            int i = -this.K;
            this.K = i;
            nm.F3(i, this, null);
            oy0.APP_ERROR.a();
            return null;
        }
        return new e24(null, getContext(), this.a, arrayList);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int height;
        int minimumWidth;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            z = true;
        } else {
            z = false;
        }
        int paddingTop = getPaddingTop();
        int M2 = nm.M(29.0f);
        StaticLayout staticLayout = this.d;
        if (staticLayout == null) {
            height = nm.M(29.0f);
        } else {
            height = staticLayout.getHeight();
        }
        int paddingBottom = getPaddingBottom() + nm.Y1(this.H, M2, height) + paddingTop;
        if (z) {
            minimumWidth = View.MeasureSpec.getSize(i);
        } else {
            minimumWidth = getMinimumWidth();
        }
        setMeasuredDimension(minimumWidth, paddingBottom);
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        if (z) {
            CharSequence charSequence = this.J;
            if (charSequence != null || (this.d != null && this.I != size)) {
                if (charSequence == null) {
                    charSequence = this.d.getText();
                }
                setText(charSequence);
                this.J = null;
                this.I = size;
            }
        }
    }

    public void setText(CharSequence charSequence) {
        float f;
        if (getMeasuredWidth() <= 0) {
            this.J = charSequence;
            return;
        }
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        if (measuredWidth <= 0) {
            this.J = charSequence;
            return;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, this.b, measuredWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        if (staticLayout.getLineCount() > 0) {
            f = this.d.getLineLeft(0);
        } else {
            f = 0.0f;
        }
        this.e = f;
        if (this.d.getLineCount() > 0) {
            this.d.getLineWidth(0);
        }
        this.f = nn.update(0, this, this.f, this.d);
    }

    @Override
    public final void updateColors() {
        try {
            TextPaint textPaint = this.b;
            if (textPaint != null) {
                textPaint.setColor(aje.u0(aje.y8, this.a));
                invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.h && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    private void set(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.Document document;
        CharSequence charSequence;
        String M0;
        if (tL_messages_stickerSet == null) {
            return;
        }
        SpannableString spannableString = new SpannableString("x " + tL_messages_stickerSet.set.title);
        spannableString.setSpan(new at4(aje.Rc, this.h.a), 0, spannableString.length(), 33);
        spannableString.setSpan(new a3f(nm.o()), 0, spannableString.length(), 33);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                document = null;
                break;
            } else if (arrayList.get(i).id == tL_messages_stickerSet.set.thumb_document_id) {
                document = arrayList.get(i);
                break;
            } else {
                i++;
            }
        }
        if (document == null && !arrayList.isEmpty()) {
            document = arrayList.get(0);
        }
        if (document != null) {
            spannableString.setSpan(new nn(document, this.b.getFontMetricsInt()), 0, 1, 33);
            charSequence = spannableString;
        } else {
            charSequence = spannableString.subSequence(2, spannableString.length());
        }
        if (!this.w) {
            M0 = ki6.M0(2131744142, null);
        } else if (this.x) {
            M0 = ki6.M0(2131744145, null);
        } else {
            M0 = ki6.M0(2131744150, null);
        }
        setText(nm.L2(M0, charSequence, "%s"));
    }

    private void set(int i) {
        boolean z = this.w;
        qh6 qh6Var = this.h;
        if (!z) {
            setText(nm.S2(ki6.G(i, "StoryContainsStickers", new Object[0]), 0, aje.u0(aje.Rc, qh6Var.a), null, null));
        } else if (this.x) {
            setText(nm.S2(ki6.G(i, "StoryContainsStickersEmoji", new Object[0]), 0, aje.u0(aje.Rc, qh6Var.a), null, null));
        } else {
            setText(nm.S2(ki6.G(i, "StoryContainsEmoji", new Object[0]), 0, aje.u0(aje.Rc, qh6Var.a), null, null));
        }
    }
}
