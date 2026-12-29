package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
public final class a1a implements v65, jn0 {
    public final RenderNode a;
    public final o79 b;
    public boolean c;

    public a1a(o79 o79Var) {
        RenderNode renderNode = new RenderNode("rtmpStreamGlass");
        this.a = renderNode;
        this.b = o79Var;
        float max = Math.max(0.0f, ((((nm.O(9.0f) * 0.57735f) + 0.5f) / 5.0f) - 0.5f) / 0.57735f);
        renderNode.setRenderEffect(RenderEffect.createBlurEffect(max, max, Shader.TileMode.CLAMP));
        renderNode.setPivotX(0.0f);
        renderNode.setPivotY(0.0f);
        renderNode.setScaleX(5.0f);
        renderNode.setScaleY(5.0f);
    }

    public final void a(int i, int i2) {
        if (!this.c && i > 0 && i2 > 0 && d65.f().a) {
            int i3 = (i + 4) / 5;
            int i4 = (i2 + 4) / 5;
            this.a.setPosition(0, 0, i3, i4);
            this.c = true;
            RecordingCanvas beginRecording = this.a.beginRecording(i3, i4);
            try {
                beginRecording.scale(0.2f, 0.2f);
                this.b.c(beginRecording);
            } finally {
                this.a.endRecording();
                this.c = false;
            }
        }
    }

    @Override
    public final in0 b() {
        return new z0a(this);
    }

    @Override
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        if (d65.f().a && canvas.isHardwareAccelerated()) {
            canvas.drawRenderNode(this.a);
        } else {
            canvas.drawColor(-14933463);
        }
        canvas.restore();
    }

    @Override
    public final void c(in0 in0Var) {
    }
}
