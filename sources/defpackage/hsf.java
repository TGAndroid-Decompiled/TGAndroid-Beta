package defpackage;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
public final class hsf extends f4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public hsf(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(e());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        l1i.d(1, allocate);
        l1i.d(0, allocate);
        l1i.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        l1i.d(this.f, allocate);
        l1i.d(this.h, allocate);
        l1i.b(allocate, 72.0d);
        l1i.b(allocate, 72.0d);
        allocate.putInt(0);
        l1i.d(1, allocate);
        allocate.put((byte) (iei.b(this.n) & 255));
        allocate.put(iei.a(this.n));
        int b = iei.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        l1i.d(24, allocate);
        l1i.d(65535, allocate);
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
