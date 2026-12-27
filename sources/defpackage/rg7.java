package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class rg7 extends FrameLayout implements a38, hrd {
    public int H;
    public int I;
    public int J;
    public CharSequence K;
    public int L;
    public SpannableStringBuilder M;
    public int N;
    public boolean O;
    public ValueAnimator P;
    public float Q;
    public Rect R;
    public Rect S;
    public final int a;
    public TLRPC.InputStickerSet b;
    public final Rect c;
    public pn d;
    public boolean e;
    public final wn6 f;
    public final TextPaint h;
    public final CharSequence n;
    public StaticLayout r;
    public final String s;
    public SpannableStringBuilder w;
    public StaticLayout x;
    public int y;

    public rg7(int i, int i2, krd krdVar, Context context, ArrayList arrayList) {
        super(context);
        String M0;
        String str;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet o0;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList2;
        String G;
        this.c = new Rect();
        this.e = false;
        this.N = -1;
        this.O = true;
        this.Q = 0.0f;
        this.a = i;
        int i3 = ord.c6;
        e4a W = ord.W(ord.u0(i3, krdVar), 0, 16);
        msd M = qsd.M(i3);
        setBackground(W);
        qsd.j(this, W, null, M, krdVar);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        textPaint.setTextSize(an.M(13.0f));
        textPaint.setColor(ord.u0(ord.y8, krdVar));
        if (arrayList.size() > 1) {
            if (i2 == 0) {
                G = qo6.G(arrayList.size(), "MessageContainsEmojiPacks", new Object[0]);
            } else {
                G = qo6.G(arrayList.size(), "MessageContainsReactionsPacks", new Object[0]);
            }
            SpannableStringBuilder X2 = an.X2(G);
            this.n = X2;
            ice[] iceVarArr = (ice[]) X2.getSpans(0, X2.length(), ice.class);
            for (int i4 = 0; iceVarArr != null && i4 < iceVarArr.length; i4++) {
                int spanStart = X2.getSpanStart(iceVarArr[i4]);
                int spanEnd = X2.getSpanEnd(iceVarArr[i4]);
                X2.removeSpan(iceVarArr[i4]);
                X2.setSpan(new yz4(this), spanStart, spanEnd, 33);
            }
        } else if (arrayList.size() == 1) {
            if (i2 == 0) {
                M0 = qo6.M0(2131748236, null);
            } else if (i2 == 3) {
                M0 = qo6.M0(2131748232, null);
            } else {
                M0 = qo6.M0(2131748231, null);
            }
            String[] split = M0.split("%s");
            if (split.length <= 1) {
                this.n = M0;
                return;
            }
            TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) arrayList.get(0);
            this.b = inputStickerSet;
            if (inputStickerSet != null && (o0 = q57.e0(i).o0(this.b, false)) != null && (stickerSet = o0.set) != null) {
                str = stickerSet.title;
                int i5 = 0;
                while (true) {
                    ArrayList<TLRPC.Document> arrayList3 = o0.documents;
                    if (arrayList3 == null || i5 >= arrayList3.size()) {
                        break;
                    } else if (o0.documents.get(i5).id == o0.set.thumb_document_id) {
                        document = o0.documents.get(i5);
                        break;
                    } else {
                        i5++;
                    }
                }
                document = null;
                if (document == null && (arrayList2 = o0.documents) != null && arrayList2.size() > 0) {
                    document = o0.documents.get(0);
                }
            } else {
                str = null;
                document = null;
            }
            if (str != null && document != null) {
                SpannableString spannableString = new SpannableString(vh7.V(document));
                spannableString.setSpan(new pg7(this, document, this.h.getFontMetricsInt()), 0, spannableString.length(), 33);
                pn l = pn.l(i, 0, document);
                this.d = l;
                qsd.x(this, l, ord.h6, krdVar, PorterDuff.Mode.SRC_IN);
                this.d.b(this);
                SpannableString spannableString2 = new SpannableString(str);
                spannableString2.setSpan(new yz4(this), 0, spannableString2.length(), 33);
                this.n = new SpannableStringBuilder().append((CharSequence) split[0]).append((CharSequence) spannableString).append(' ').append((CharSequence) spannableString2).append((CharSequence) split[1]);
                this.Q = 1.0f;
                this.b = null;
                return;
            }
            this.n = split[0];
            this.s = split[1];
            wn6 wn6Var = new wn6(krdVar);
            this.f = wn6Var;
            wn6Var.l = ord.A8;
            wn6Var.m = ord.c6;
            wn6Var.k(4.0f);
        } else if (i2 == 4) {
            this.n = an.S2(qo6.M0(2131744318, null), ord.Rc, 2, null, krdVar);
        }
    }

    public final int a(int i, boolean z) {
        int i2;
        float f;
        float f2;
        int i3 = 0;
        if (i <= 0) {
            return 0;
        }
        CharSequence charSequence = this.K;
        TextPaint textPaint = this.h;
        CharSequence charSequence2 = this.n;
        if (charSequence2 != charSequence || this.J != i) {
            if (charSequence2 != null) {
                StaticLayout staticLayout = new StaticLayout(charSequence2, 0, charSequence2.length(), textPaint, Math.max(i, 0), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.r = staticLayout;
                wn6 wn6Var = this.f;
                if (wn6Var != null && this.S == null) {
                    int lineCount = staticLayout.getLineCount() - 1;
                    this.y = an.M(2.0f) + ((int) this.r.getPrimaryHorizontal(charSequence2.length()));
                    this.H = this.r.getLineTop(lineCount);
                    this.I = r3 - this.H;
                    float min = Math.min(an.M(100.0f), this.r.getWidth() - this.y);
                    Rect rect = this.R;
                    if (rect == null) {
                        rect = new Rect();
                        this.R = rect;
                    }
                    int i4 = this.y;
                    rect.set(i4, this.H, (int) (i4 + min), r3);
                    wn6Var.setBounds(this.R);
                    this.e = true;
                }
            } else {
                this.r = null;
                this.e = false;
            }
            this.K = charSequence2;
            this.J = i;
        }
        SpannableStringBuilder spannableStringBuilder = this.w;
        if (spannableStringBuilder != this.M || this.L != i) {
            if (spannableStringBuilder != null) {
                SpannableStringBuilder spannableStringBuilder2 = this.w;
                i2 = i;
                this.x = new StaticLayout(spannableStringBuilder2, 0, spannableStringBuilder2.length(), textPaint, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            } else {
                i2 = i;
                this.x = null;
            }
            this.M = this.w;
            this.L = i2;
        }
        StaticLayout staticLayout2 = this.r;
        if (staticLayout2 != null) {
            i3 = staticLayout2.getHeight();
        }
        StaticLayout staticLayout3 = this.x;
        if (staticLayout3 != null) {
            float height = staticLayout3.getHeight() - this.I;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = this.Q;
            }
            f = height * f2;
        } else {
            f = 0.0f;
        }
        return i3 + ((int) f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.y8));
    }

    @Override
    public final void didReceivedNotification(int r8, int r9, java.lang.Object... r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pn pnVar = this.d;
        if (pnVar != null) {
            pnVar.b(this);
        }
        e38.f(this.a).b(this, e38.D0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pn pnVar = this.d;
        if (pnVar != null) {
            pnVar.o(this);
        }
        e38.f(this.a).n(this, e38.D0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Rect rect;
        super.onDraw(canvas);
        if (this.r != null) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            TextPaint textPaint = this.h;
            textPaint.setAlpha(255);
            this.r.draw(canvas);
            wn6 wn6Var = this.f;
            if (wn6Var != null && this.e) {
                wn6Var.setAlpha((int) ((1.0f - this.Q) * 255.0f));
                Rect rect2 = this.R;
                if (rect2 != null && (rect = this.S) != null) {
                    float f = this.Q;
                    Rect rect3 = an.Q;
                    an.a2(rect2, rect, f, rect3);
                    wn6Var.setBounds(rect3);
                }
                wn6Var.draw(canvas);
                invalidate();
            }
            if (this.x != null) {
                canvas.save();
                canvas.translate(0.0f, this.H);
                textPaint.setAlpha((int) (this.Q * 255.0f));
                this.x.draw(canvas);
                canvas.restore();
            }
            pn pnVar = this.d;
            if (pnVar != null) {
                pnVar.setAlpha((int) (this.Q * 255.0f));
                this.d.setBounds(this.c);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setPadding(an.M(13.0f), an.M(8.0f), an.M(13.0f), an.M(8.0f));
        int size = View.MeasureSpec.getSize(i);
        if (this.O && (i3 = this.N) > 0) {
            size = Math.min(size, i3);
        }
        this.N = size;
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        if (paddingLeft < 0) {
            paddingLeft = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + a(paddingLeft, false), 1073741824));
    }

    @Override
    public final void updateColors() {
        TextPaint textPaint = this.h;
        if (textPaint != null) {
            try {
                int alpha = textPaint.getAlpha();
                textPaint.setColor(ord.v0(null, ord.y8, false));
                textPaint.setAlpha(alpha);
                invalidate();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }
}
