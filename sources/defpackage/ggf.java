package defpackage;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
public final class ggf extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public ggf(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(e());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        mph.d(1, allocate);
        mph.d(0, allocate);
        mph.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        mph.d(this.f, allocate);
        mph.d(this.h, allocate);
        mph.b(allocate, 72.0d);
        mph.b(allocate, 72.0d);
        allocate.putInt(0);
        mph.d(1, allocate);
        allocate.put((byte) (q1i.b(this.n) & 255));
        allocate.put(q1i.a(this.n));
        int b = q1i.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        mph.d(24, allocate);
        mph.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        d(writableByteChannel);
    }

    @Override
    public final long getSize() {
        int i;
        long b = b();
        long j = 78 + b;
        if (b + 86 >= 4294967296L) {
            i = 16;
        } else {
            i = 8;
        }
        return j + i;
    }
}
