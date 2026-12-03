package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public interface jq6 {
    void a(int i, g63 g63Var, long j, int i2);

    void b(int i, int i2, int i3, long j);

    void c(int i);

    void d();

    void e(int i, long j);

    int f();

    void flush();

    int g(MediaCodec.BufferInfo bufferInfo);

    ByteBuffer getInputBuffer(int i);

    ByteBuffer getOutputBuffer(int i);

    MediaFormat getOutputFormat();

    void h(fxb fxbVar);

    void i(int i);

    boolean j(ap3 ap3Var);

    void k(Surface surface);

    void l(ArrayList arrayList);

    void m(ar6 ar6Var, Handler handler);

    void n(ArrayList arrayList);

    void release();

    void setParameters(Bundle bundle);
}
